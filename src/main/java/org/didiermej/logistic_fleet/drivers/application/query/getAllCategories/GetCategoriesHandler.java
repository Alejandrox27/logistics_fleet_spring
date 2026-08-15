package org.didiermej.logistic_fleet.drivers.application.query.getAllCategories;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.drivers.domain.entity.LicenseCategory;
import org.didiermej.logistic_fleet.drivers.domain.port.LicenseCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetCategoriesHandler implements RequestHandler<GetCategoriesRequest, GetCategoriesResponse> {

    private final LicenseCategoryRepository licenseCategoryRepository;

    @Override
    public GetCategoriesResponse handle(GetCategoriesRequest request) {
        List<LicenseCategory> categories = licenseCategoryRepository.findAll();
        
        return GetCategoriesResponse.builder()
                .categories(categories)
                .build();
    }

    @Override
    public Class<GetCategoriesRequest> getRequestType() {
        return GetCategoriesRequest.class;
    }
}
