package edu.rutmiit.demo.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Unary RPC: один запрос → один ответ
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.66.0)",
    comments = "Source: book_analytics.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExchangeAnalyticsGrpc {

  private ExchangeAnalyticsGrpc() {}

  public static final java.lang.String SERVICE_NAME = "exchangeanalytics.ExchangeAnalytics";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<edu.rutmiit.demo.grpc.AnalyzeExchangeRequest,
      edu.rutmiit.demo.grpc.AnalyzeExchangeResponse> getAnalyzeExchangeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AnalyzeExchange",
      requestType = edu.rutmiit.demo.grpc.AnalyzeExchangeRequest.class,
      responseType = edu.rutmiit.demo.grpc.AnalyzeExchangeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<edu.rutmiit.demo.grpc.AnalyzeExchangeRequest,
      edu.rutmiit.demo.grpc.AnalyzeExchangeResponse> getAnalyzeExchangeMethod() {
    io.grpc.MethodDescriptor<edu.rutmiit.demo.grpc.AnalyzeExchangeRequest, edu.rutmiit.demo.grpc.AnalyzeExchangeResponse> getAnalyzeExchangeMethod;
    if ((getAnalyzeExchangeMethod = ExchangeAnalyticsGrpc.getAnalyzeExchangeMethod) == null) {
      synchronized (ExchangeAnalyticsGrpc.class) {
        if ((getAnalyzeExchangeMethod = ExchangeAnalyticsGrpc.getAnalyzeExchangeMethod) == null) {
          ExchangeAnalyticsGrpc.getAnalyzeExchangeMethod = getAnalyzeExchangeMethod =
              io.grpc.MethodDescriptor.<edu.rutmiit.demo.grpc.AnalyzeExchangeRequest, edu.rutmiit.demo.grpc.AnalyzeExchangeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AnalyzeExchange"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  edu.rutmiit.demo.grpc.AnalyzeExchangeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  edu.rutmiit.demo.grpc.AnalyzeExchangeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExchangeAnalyticsMethodDescriptorSupplier("AnalyzeExchange"))
              .build();
        }
      }
    }
    return getAnalyzeExchangeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExchangeAnalyticsStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExchangeAnalyticsStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExchangeAnalyticsStub>() {
        @java.lang.Override
        public ExchangeAnalyticsStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExchangeAnalyticsStub(channel, callOptions);
        }
      };
    return ExchangeAnalyticsStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExchangeAnalyticsBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExchangeAnalyticsBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExchangeAnalyticsBlockingStub>() {
        @java.lang.Override
        public ExchangeAnalyticsBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExchangeAnalyticsBlockingStub(channel, callOptions);
        }
      };
    return ExchangeAnalyticsBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExchangeAnalyticsFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExchangeAnalyticsFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExchangeAnalyticsFutureStub>() {
        @java.lang.Override
        public ExchangeAnalyticsFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExchangeAnalyticsFutureStub(channel, callOptions);
        }
      };
    return ExchangeAnalyticsFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Unary RPC: один запрос → один ответ
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Анализирует валютный обмен и возвращает вычисленные метрики
     * </pre>
     */
    default void analyzeExchange(edu.rutmiit.demo.grpc.AnalyzeExchangeRequest request,
        io.grpc.stub.StreamObserver<edu.rutmiit.demo.grpc.AnalyzeExchangeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAnalyzeExchangeMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ExchangeAnalytics.
   * <pre>
   * Unary RPC: один запрос → один ответ
   * </pre>
   */
  public static abstract class ExchangeAnalyticsImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ExchangeAnalyticsGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ExchangeAnalytics.
   * <pre>
   * Unary RPC: один запрос → один ответ
   * </pre>
   */
  public static final class ExchangeAnalyticsStub
      extends io.grpc.stub.AbstractAsyncStub<ExchangeAnalyticsStub> {
    private ExchangeAnalyticsStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExchangeAnalyticsStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExchangeAnalyticsStub(channel, callOptions);
    }

    /**
     * <pre>
     * Анализирует валютный обмен и возвращает вычисленные метрики
     * </pre>
     */
    public void analyzeExchange(edu.rutmiit.demo.grpc.AnalyzeExchangeRequest request,
        io.grpc.stub.StreamObserver<edu.rutmiit.demo.grpc.AnalyzeExchangeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAnalyzeExchangeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ExchangeAnalytics.
   * <pre>
   * Unary RPC: один запрос → один ответ
   * </pre>
   */
  public static final class ExchangeAnalyticsBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ExchangeAnalyticsBlockingStub> {
    private ExchangeAnalyticsBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExchangeAnalyticsBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExchangeAnalyticsBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Анализирует валютный обмен и возвращает вычисленные метрики
     * </pre>
     */
    public edu.rutmiit.demo.grpc.AnalyzeExchangeResponse analyzeExchange(edu.rutmiit.demo.grpc.AnalyzeExchangeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAnalyzeExchangeMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ExchangeAnalytics.
   * <pre>
   * Unary RPC: один запрос → один ответ
   * </pre>
   */
  public static final class ExchangeAnalyticsFutureStub
      extends io.grpc.stub.AbstractFutureStub<ExchangeAnalyticsFutureStub> {
    private ExchangeAnalyticsFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExchangeAnalyticsFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExchangeAnalyticsFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Анализирует валютный обмен и возвращает вычисленные метрики
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<edu.rutmiit.demo.grpc.AnalyzeExchangeResponse> analyzeExchange(
        edu.rutmiit.demo.grpc.AnalyzeExchangeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAnalyzeExchangeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ANALYZE_EXCHANGE = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_ANALYZE_EXCHANGE:
          serviceImpl.analyzeExchange((edu.rutmiit.demo.grpc.AnalyzeExchangeRequest) request,
              (io.grpc.stub.StreamObserver<edu.rutmiit.demo.grpc.AnalyzeExchangeResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getAnalyzeExchangeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              edu.rutmiit.demo.grpc.AnalyzeExchangeRequest,
              edu.rutmiit.demo.grpc.AnalyzeExchangeResponse>(
                service, METHODID_ANALYZE_EXCHANGE)))
        .build();
  }

  private static abstract class ExchangeAnalyticsBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExchangeAnalyticsBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return edu.rutmiit.demo.grpc.ExchangeAnalyticsProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExchangeAnalytics");
    }
  }

  private static final class ExchangeAnalyticsFileDescriptorSupplier
      extends ExchangeAnalyticsBaseDescriptorSupplier {
    ExchangeAnalyticsFileDescriptorSupplier() {}
  }

  private static final class ExchangeAnalyticsMethodDescriptorSupplier
      extends ExchangeAnalyticsBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ExchangeAnalyticsMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (ExchangeAnalyticsGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExchangeAnalyticsFileDescriptorSupplier())
              .addMethod(getAnalyzeExchangeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
