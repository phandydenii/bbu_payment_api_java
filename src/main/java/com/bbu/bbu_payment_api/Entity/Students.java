package com.bbu.bbu_payment_api.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "STUDENT")
@Data                       // generates getters, setters, toString, equals, hashCode
@NoArgsConstructor          // generates a no-args constructor
@AllArgsConstructor         // generates a constructor with all fields
@Builder                    // enables builder pattern
public class Students {

    @Id
    @Column(name = "STUDENT_ID", length = 10, nullable = false)
    public String studentId;

    @Column(name = "STUDENT_NAME", length = 30, nullable = false)
    public String studentName;

    @Column(name = "STUDENT_NAME_IN_KHMER", length = 30)
    public String studentNameInKhmer;

    @Column(name = "SEX", length = 6, nullable = false)
    public String sex;

    @Column(name = "DATE_OF_BIRTH", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    public Date dateOfBirth;

    @Column(name = "PLACE_OF_BIRTH_ID")
    public Integer placeOfBirthId;

    @Column(name = "RACE_ID")
    public Integer raceId;

    @Column(name = "NATIONALITY_ID")
    public Integer nationalityId;

    @Column(name = "MARITAL_STATUS", length = 15)
    public String maritalStatus;

    @Column(name = "HIGH_SCHOOL_GRADUATED_YEAR")
    public Integer highSchoolGraduatedYear;

    @Column(name = "FROM_PROVINCE_ID")
    public Integer fromProvinceId;

    @Column(name = "FROM_HIGH_SCHOOL_NAME_IN_KHMER", length = 100)
    public String fromHighSchoolNameInKhmer;

    @Column(name = "JOB_ID")
    public Integer jobId;

    @Column(name = "MOTHER_NAME_IN_KHMER", length = 100)
    public String motherNameInKhmer;

    @Column(name = "MOTHER_OCCUPATION_IN_KHMER", length = 100)
    public String motherOccupationInKhmer;

    @Column(name = "FATHER_NAME_IN_KHMER", length = 100)
    public String fatherNameInKhmer;

    @Column(name = "FATHER_OCCUPATION_IN_KHMER", length = 100)
    public String fatherOccupationInKhmer;

    @Column(name = "PHONE", length = 45)
    public String phone;

    @Column(name = "EMAIL", length = 40)
    public String email;

    @Column(name = "ADDRESS", length = 150)
    public String address;

    @Column(name = "ADDRESS_IN_KHMER", length = 200)
    public String addressInKhmer;

    @Column(name = "CONTACT_PERSON_ID")
    public Integer contactPersonId;

    @Column(name = "FIELD_ID", nullable = false)
    public Integer fieldId;

    @Column(name = "IS_PHOTO_RECEIVED")
    public Integer isPhotoReceived;

    @Column(name = "NOTE", length = 600)
    public String note;

    @Column(name = "STATUS", length = 15, nullable = false)
    public String status;

    @Column(name = "IS_CONTINUED_STUDENT")
    public Integer isContinuedStudent;

    @Column(name = "ASSOCIATE_TO_BACHELOR")
    public Integer associateToBachelor;

    @Column(name = "APPROVED_DATE")
    public String approvedDate;

    @Column(name = "GRADUATE_LETTER_NO", length = 10)
    public String graduateLetterNo;

    @Column(name = "IS_ACCEPT_CERTIFICATE")
    public Boolean isAcceptCertificate;

    @Column(name = "ACCEPT_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    public Date acceptDate;

    @Column(name = "CERTIFICATE_NO", length = 10)
    public String certificateNo;

    @Column(name = "CERTIFICATE_OUT")
    public Boolean certificateOut;

    @Lob
    @Column(name = "PHOTO")
    public byte[] photo;

    @Column(name = "CARD_IS_PRINT")
    public Boolean cardIsPrint;

    @Column(name = "PRINT_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    public Date printDate;

    @Column(name = "FOUND_CERTIFICATE_IS_PRINT")
    public Boolean foundCertificateIsPrint;

    @Column(name = "CHECKCOMPLETE")
    public Boolean checkcomplete;

    @Column(name = "CHECKCOMPLETENOTE", length = 500)
    public String checkcompleteNote;

    @Column(name = "CHECKCOMPLETE_TERM")
    public Integer checkcompleteTerm;

    @Column(name = "DISABILITYID")
    public Integer disabilityId;

    @Column(name = "documentin", length = 50)
    public String documentin;

    @Column(name = "documentout", length = 50)
    public String documentout;

    @Column(name = "noteticket", length = 200)
    public String noteticket;

    @Column(name = "UPDATE_BY", length = 50)
    public String updateBy;

    @Column(name = "UPDATE_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    public Date updateDate;

    @Column(name = "IS_AUTHENTICATED")
    public Boolean isAuthenticated;

    @Column(name = "AUTHENTICATED_NO", length = 50)
    public String authenticatedNo;

    @Column(name = "URL")
    public String url;

    @Column(name = "DOCUMENT_KEY")
    public String documentKey;

    @Column(name = "QRCODE_DATA")
    public String qrcodeData;

    @Column(name = "COUNT_PRINT")
    public Integer countPrint;

    @Column(name = "IS_PRINT_CERTIFICATE")
    public Boolean isPrintCertificate;

    @Column(name = "IS_REQUEST")
    public Boolean isRequest;

    @Column(name = "GRADUATION_DATE")
    @Temporal(TemporalType.DATE)
    public Date graduationDate;

    @Column(name = "CERTIFICATE_CODE", length = 50)
    public String certificateCode;

    @Column(name = "IGNOR")
    public Boolean ignor;

    @Column(name = "IGNOR_REASON", length = 100)
    public String ignorReason;

    @Column(name = "LOCKED")
    public Boolean locked;

//    @Column(name = "HIGHT_SCHOOL_TYPE_ID")
//    public Integer hightSchoolTypeId;
}