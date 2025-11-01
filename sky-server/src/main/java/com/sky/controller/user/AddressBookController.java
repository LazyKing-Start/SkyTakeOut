package com.sky.controller.user;

import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.context.BaseContext;
import com.sky.entity.AddressBook;
import com.sky.result.Result;
import com.sky.service.AddressBookService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 *地址簿相关接口
 * @Author 刘凯
 * @date 2025年10月14日12:22
 */
@RestController("userAddressBookController")
@RequestMapping("/user/addressBook")
@Api("C端-地址簿相关接口")
@Slf4j
public class AddressBookController {
    @Autowired
    private AddressBookService addressBookService;

    /**
     * 查询当前登录用户所有地址信息接口
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("C端-查询当前登录用户所有地址信息接口")
    public Result<List<AddressBook>> list(){
        AddressBook addressBook = new AddressBook();
        addressBook.setUserId(BaseContext.getCurrentId());
        log.info("开始查询当前用户地址信息:{}",addressBook);
        List<AddressBook> list = addressBookService.list(addressBook);
        return Result.success(list);
    }

    /**
     * 新增地址接口
     * @param addressBook
     * @return
     */
    @PostMapping
    @ApiOperation("C端-新增地址接口")
    public Result<AddressBook> add(@RequestBody AddressBook addressBook){
        log.info("开始新增地址信息:{}",addressBook);
        addressBookService.add(addressBook);
        return Result.success();
    }

    /**
     * 根据id查询地址
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @ApiOperation("C端-根据id查询地址")
    public Result<AddressBook> getAddressById(@PathVariable Long id){
        log.info("开始根据id查询地址信息:{}",id);
        AddressBook addressBook = addressBookService.getAddressById(id);
        return Result.success(addressBook);
    }

    /**
     * 根据id修改地址
     * @param addressBook
     * @return
     */
    @PutMapping
    @ApiOperation("C端-根据id修改地址")
    public Result update(@RequestBody AddressBook addressBook){
        log.info("开始修改地址信息:{}",addressBook);
        addressBookService.update(addressBook);
        return Result.success();
    }

    /**
     * 根据id删除地址
     * @param id
     * @return
     */
    @DeleteMapping
    @ApiOperation("C端-根据id删除地址")
    public Result deleteById(Long id){
        log.info("开始根据id删除地址:{}",id);
        addressBookService.deleteById(id);
        return Result.success();
    }

    /**
     *查询默认地址
     * @return
     */
    @GetMapping("/default")
    @ApiOperation("C端-查询默认地址")
    public Result<AddressBook> getDefaultAddressBook(){
        log.info("开始查询查询默认地址");
        AddressBook addressBook = new AddressBook();
        addressBook.setUserId(BaseContext.getCurrentId());
        addressBook.setIsDefault(StatusConstant.ENABLE);
        List<AddressBook> list = addressBookService.list(addressBook);
        if (list != null && list.size() > 0) {
            return Result.success(list.get(0));
        }
        return Result.error(MessageConstant.NOT_FOUND_DEFAULT_ADDRESS);
    }

    /**
     * 设置默认地址
     * @param addressBook
     * @return
     */
    @PutMapping("/default")
    @ApiOperation("C端-设置默认地址")
    public Result setDefaultAddressBook(@RequestBody AddressBook addressBook){
        addressBookService.setDefaultAddressBook(addressBook);
        return Result.success();
    }
}
