package com.omerfarukyerlikaya.Gallerist.service.impl;

import com.omerfarukyerlikaya.Gallerist.controller.request.CreateSaledCarRequest;
import com.omerfarukyerlikaya.Gallerist.controller.response.CurrencyRatesResponse;
import com.omerfarukyerlikaya.Gallerist.exception.*;
import com.omerfarukyerlikaya.Gallerist.mapper.SaledCarEntityToSaledCarMapper;
import com.omerfarukyerlikaya.Gallerist.model.domain.*;
import com.omerfarukyerlikaya.Gallerist.model.entity.*;
import com.omerfarukyerlikaya.Gallerist.model.enums.CarStatusType;
import com.omerfarukyerlikaya.Gallerist.model.enums.CurrencyType;
import com.omerfarukyerlikaya.Gallerist.repository.*;
import com.omerfarukyerlikaya.Gallerist.service.CurrencyRatesService;
import com.omerfarukyerlikaya.Gallerist.service.SaledCarService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class SaledCarServiceImpl implements SaledCarService {

    private final SaledCarEntityToSaledCarMapper saledCarEntityToSaledCarMapper;
    private final SaledCarRepository saledCarRepository;
    private final GalleristRepository galleristRepository;
    private final CustomerRepository customerRepository;
    private final CarRepository carRepository;
    private final CurrencyRatesService currencyRatesService;
    private final GalleristCarRepository galleristCarRepository;

    @Override
    @Transactional
    public SaledCar buyCar(CreateSaledCarRequest createSaledCarRequest) {

        if (!isCarBelongsToGallerist(createSaledCarRequest.galleristId(), createSaledCarRequest.carId())) {
            throw new CarOwnershipException(createSaledCarRequest.galleristId());
        }

        if (!checkCarStatus(createSaledCarRequest.carId())) {
            throw new CarAlreadySoldException(createSaledCarRequest.carId());
        }
        if (!checkAmount(createSaledCarRequest)) {
            throw new InsufficientFundsException();
        }

        SaledCarEntity saledCarEntity = createSaledCar(createSaledCarRequest);
        SaledCarEntity savedSaledCar = saledCarRepository.save(saledCarEntity);

        CarEntity car = savedSaledCar.getCarEntity();
        car.setCarStatusType(CarStatusType.SALED);
        carRepository.save(car);

        CustomerEntity customer = savedSaledCar.getCustomerEntity();
        customer.getAccountEntity().setAmount(remaningCustomerAmount(customer, car));
        customerRepository.save(customer);

        return saledCarEntityToSaledCarMapper.map(savedSaledCar);
    }
    private boolean isCarBelongsToGallerist(Long galleristId, Long carId) {
        return galleristCarRepository.existsByGallerist_IdAndCar_Id(galleristId, carId);
    }

    public boolean checkAmount(CreateSaledCarRequest createSaledCarRequest){
        CustomerEntity customerEntity=customerRepository.findById(createSaledCarRequest.customerId())
                .orElseThrow(CustomerNotFoundException::new);

        CarEntity carEntity = carRepository.findById(createSaledCarRequest.carId())
                .orElseThrow(CarNotFoundException::new);

        BigDecimal customerUSDAmount = convertCustomerAmountToUSD(customerEntity);
        if(customerUSDAmount.compareTo(carEntity.getPrice())==0 || customerUSDAmount.compareTo(carEntity.getPrice())>0){
            return true;
        }
        return false;

    }

    private BigDecimal remaningCustomerAmount(CustomerEntity customer, CarEntity car) {

        BigDecimal customerUSDAmount = convertCustomerAmountToUSD(customer);
        BigDecimal remaningCustomerUSDAmount = customerUSDAmount.subtract(car.getPrice());

        if (customer.getAccountEntity().getCurrencyType() == CurrencyType.TL) {
            LocalDate today = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            String formattedDate = today.format(formatter);
            CurrencyRatesResponse currencyRatesResponse = currencyRatesService.getCurrencyRates(formattedDate, formattedDate);
            if (currencyRatesResponse == null || currencyRatesResponse.items() == null || currencyRatesResponse.items().isEmpty()) {
                throw new CurrencyRateFetchException();
            }
            BigDecimal usdRate = new BigDecimal(currencyRatesResponse.items().get(0).usd());
            return remaningCustomerUSDAmount.multiply(usdRate);
        }
        return remaningCustomerUSDAmount;
    }


    public BigDecimal convertCustomerAmountToUSD(CustomerEntity customer) {

        if (customer.getAccountEntity().getCurrencyType() == CurrencyType.USD) {
            return customer.getAccountEntity().getAmount();
        }

        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formattedDate = today.format(formatter);

        CurrencyRatesResponse currencyRatesResponse = currencyRatesService.getCurrencyRates(formattedDate, formattedDate);

        if (currencyRatesResponse == null || currencyRatesResponse.items() == null || currencyRatesResponse.items().isEmpty()) {
            throw new CurrencyRateFetchException();
        }

        BigDecimal usdRate = new BigDecimal(currencyRatesResponse.items().get(0).usd());

        BigDecimal customerAmountInTL = customer.getAccountEntity().getAmount();
        return customerAmountInTL.divide(usdRate, 2, RoundingMode.HALF_UP);
    }


    public boolean checkCarStatus(Long carId){
        CarEntity car= carRepository.findById(carId).orElseThrow(CarNotFoundException::new);

        return car.getCarStatusType() != CarStatusType.SALED;
    }


    private SaledCarEntity createSaledCar(CreateSaledCarRequest createSaledCarRequest){
        GalleristEntity gallerist = galleristRepository.findById(createSaledCarRequest.galleristId())
                .orElseThrow(GalleristNotFoundException::new);

        CustomerEntity customer = customerRepository.findById(createSaledCarRequest.customerId())
                .orElseThrow(CustomerNotFoundException::new);

        CarEntity car =carRepository.findById(createSaledCarRequest.carId())
                .orElseThrow(CarNotFoundException::new);

        SaledCarEntity saledCarEntity= SaledCarEntity.builder()
                .galleristEntity(gallerist)
                .carEntity(car)
                .customerEntity(customer)
                .build();


        return saledCarEntity;
    }


}
