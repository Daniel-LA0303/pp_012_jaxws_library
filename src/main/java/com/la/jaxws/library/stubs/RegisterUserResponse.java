
package com.la.jaxws.library.stubs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType>
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="apiResponse" type="{http://ejemplo.com/ws}ApiResponse"/>
 *         <element name="userInfo" type="{http://ejemplo.com/ws}UserInfo" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "apiResponse",
    "userInfo"
})
@XmlRootElement(name = "registerUserResponse")
public class RegisterUserResponse {

    @XmlElement(required = true)
    protected ApiResponse apiResponse;
    protected UserInfo userInfo;

    /**
     * Obtiene el valor de la propiedad apiResponse.
     * 
     * @return
     *     possible object is
     *     {@link ApiResponse }
     *     
     */
    public ApiResponse getApiResponse() {
        return apiResponse;
    }

    /**
     * Define el valor de la propiedad apiResponse.
     * 
     * @param value
     *     allowed object is
     *     {@link ApiResponse }
     *     
     */
    public void setApiResponse(ApiResponse value) {
        this.apiResponse = value;
    }

    /**
     * Obtiene el valor de la propiedad userInfo.
     * 
     * @return
     *     possible object is
     *     {@link UserInfo }
     *     
     */
    public UserInfo getUserInfo() {
        return userInfo;
    }

    /**
     * Define el valor de la propiedad userInfo.
     * 
     * @param value
     *     allowed object is
     *     {@link UserInfo }
     *     
     */
    public void setUserInfo(UserInfo value) {
        this.userInfo = value;
    }

}
