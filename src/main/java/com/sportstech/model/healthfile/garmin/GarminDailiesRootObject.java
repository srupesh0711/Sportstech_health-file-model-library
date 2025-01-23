package com.sportstech.model.healthfile.garmin;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GarminDailiesRootObject {

	private List<GarminDailyMetrics> dailies;

}
