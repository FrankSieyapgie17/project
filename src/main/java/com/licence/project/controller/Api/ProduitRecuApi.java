package com.licence.project.controller.Api;

import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;

import static com.licence.project.Utils.Constance.APP_ROOT;

@Api(APP_ROOT + "/prodiutRecu")
@RequestMapping
public interface ProduitRecuApi {
}
