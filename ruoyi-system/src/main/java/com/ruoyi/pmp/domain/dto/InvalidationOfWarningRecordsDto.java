package com.ruoyi.pmp.domain.dto;

import com.ruoyi.pmp.domain.InvalidationOfWarningRecords;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.web.multipart.MultipartFile;

@EqualsAndHashCode(callSuper = true)
@Data
public class InvalidationOfWarningRecordsDto extends InvalidationOfWarningRecords {

    private MultipartFile[] uploadMediaFiles;

}
