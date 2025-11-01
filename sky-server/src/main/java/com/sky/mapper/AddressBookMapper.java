package com.sky.mapper;

import com.sky.entity.AddressBook;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AddressBookMapper {
    /**
     * 查询当前登录用户所有地址信息接口
     * @param addressBook
     * @return
     */
    List<AddressBook> list(AddressBook addressBook);

    /**
     * 新增地址接口
     * @param addressBook
     */
    @Insert("INSERT INTO address_book (user_id, consignee, phone, sex, province_code, province_name, city_code, city_name, district_code,district_name, detail, label, is_default)" +
            "VALUES (#{userId}, #{consignee}, #{phone}, #{sex}, #{provinceCode}, #{provinceName}, #{cityCode}, #{cityName},#{districtCode}, #{districtName}, #{detail}, #{label}, #{isDefault})")
    void insert(AddressBook addressBook);

    /**
     * 根据id查询地址
     * @param id
     * @return
     */
    @Select("SELECT * FROM address_book WHERE id = #{id}")
    AddressBook getAddressById(Long id);

    /**
     * 根据id修改地址
     * @param addressBook
     */
    void update(AddressBook addressBook);

    /**
     * 根据id删除地址
     * @param id
     */
    @Delete("DELETE FROM address_book WHERE id = #{id}")
    void deleteById(Long id);

    /**
     * 将当前用户地址全部设置为非默认
     * @param addressBook
     */
    @Update("UPDATE address_book SET is_default = #{isDefault} WHERE user_id = #{userId}")
    void updateDefaultAddressByUserId(AddressBook addressBook);
}
