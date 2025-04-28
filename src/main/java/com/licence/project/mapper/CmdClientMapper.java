package com.licence.project.mapper;

import com.licence.project.dto.CmdClientDto;
import com.licence.project.models.CmdClient;
import org.mapstruct.Mapper;

@Mapper(componentModel = "sprinf")
public interface CmdClientMapper extends EntityMapper<CmdClientDto, CmdClient> {

}
