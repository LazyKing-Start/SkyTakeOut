package com.sky.controller.user;

import com.sky.dto.OrdersDTO;
import com.sky.dto.OrdersPaymentDTO;
import com.sky.dto.OrdersSubmitDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.OrderService;
import com.sky.vo.OrderPaymentVO;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 *订单相关接口
 * @Author 刘凯
 * @date 2025年10月14日18:41
 */
@RestController("userOrderController")
@RequestMapping("/user/order")
@Api(tags = "C端-订单相关接口")
@Slf4j
public class OrderController {
    @Autowired
    private OrderService orderService;

    /**
     * 用户下单相关接口
     * @param ordersSubmitDTO
     * @return
     */
    @PostMapping("/submit")
    @ApiOperation("用户下单相关接口")
    public Result<OrderSubmitVO> submit(@RequestBody OrdersSubmitDTO ordersSubmitDTO) {
        log.info("开始处理用户下单信息:{}", ordersSubmitDTO);
        OrderSubmitVO orderSubmitVO =  orderService.submitOrder(ordersSubmitDTO);
        return Result.success(orderSubmitVO);
    }

    /**
     * 订单支付
     *
     * @param ordersPaymentDTO
     * @return
     */
    @PutMapping("/payment")
    @ApiOperation("订单支付")
    public Result<OrderPaymentVO> payment(@RequestBody OrdersPaymentDTO ordersPaymentDTO) throws Exception {
        log.info("订单支付：{}", ordersPaymentDTO);
        OrderPaymentVO orderPaymentVO = orderService.payment(ordersPaymentDTO);
        log.info("生成预支付交易单：{}", orderPaymentVO);
        return Result.success(orderPaymentVO);
    }

    /**
     * C端-历史订单查询接口
     * @param page
     * @param pageSize
     * @param status
     * @return
     */
    @GetMapping("/historyOrders")
    @ApiOperation("C端-历史订单查询接口")
    public Result<PageResult> page(int page,int pageSize,Integer status){
        log.info("开始进行订单历史查询,参数为:{},{},{}",page,pageSize,status);
        PageResult pageResult = orderService.pageQueryByUser(page,pageSize,status);
        return Result.success(pageResult);
    }

    /**
     * C端-查询订单详细信息
     * @param orderId
     * @return
     */
    @GetMapping("/orderDetail/{id}")
    @ApiOperation("C端-查询订单详细信息")
    public Result<OrderVO> detail(@PathVariable("id") Long orderId){
        log.info("开始查询订单详细信息,参数为:{}",orderId);
        OrderVO orderVO = orderService.getOrderDetailByOrderId(orderId);
        return Result.success(orderVO);
    }

    /**
     * C端-取消订单
     * @param id
     * @return
     */
    @PutMapping("/cancel/{id}")
    @ApiOperation("C端-取消订单")
    public Result cancel(@PathVariable Long id) throws Exception {
        log.info("开始取消订单,参数为:{}",id);
        orderService.cancelOrder(id);
        return Result.success();
    }

    /**
     * C端-再来一单
     * @param id
     * @return
     */
    @PostMapping("/repetition/{id}")
    @ApiOperation("C端-再来一单")
    public Result repetition(@PathVariable Long id){
        log.info("开始再来一单业务功能,订单id{}",id);
        orderService.repetition(id);
        return Result.success();
    }

    /**
     * C端-客户催单
     * @return
     */
    @GetMapping("/reminder/{id}")
    @ApiOperation("C端-客户催单")
    public Result reminder(@PathVariable Long id){
        orderService.reminder(id);
        return Result.success();
    }
}
