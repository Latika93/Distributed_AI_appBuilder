package com.aiAppBuilder.account_service.account_service.mapper;

import com.aiAppBuilder.account_service.account_service.dto.subscription.SubscriptionResponse;
import com.aiAppBuilder.account_service.account_service.entity.Plan;
import com.aiAppBuilder.account_service.account_service.entity.Subscription;
import com.aiAppBuilder.common_lib.common_lib.dto.PlanDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubscriptionMapper {

    SubscriptionResponse toSubscriptionResponse(Subscription subscription);

    PlanDto toPlanResponse(Plan plan);
}
