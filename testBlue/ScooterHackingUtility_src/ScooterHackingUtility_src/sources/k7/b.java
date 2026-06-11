package k7;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private a f7364a;

    /* renamed from: b  reason: collision with root package name */
    private EnumC0119b f7365b;

    /* renamed from: c  reason: collision with root package name */
    private byte f7366c;

    /* renamed from: d  reason: collision with root package name */
    private byte f7367d;

    /* renamed from: e  reason: collision with root package name */
    private byte f7368e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f7369f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f7370g = true;

    /* loaded from: classes.dex */
    public enum a {
        SystemInteraction,
        WriteRegister,
        WriteRegisterNoReply,
        ReadRegister,
        ReadRegisterNoRetry,
        AwaitStartUpdateMsg,
        AwaitPageUpdateMsg,
        AwaitChecksumUpdateMsg,
        FinishUpdateMsg,
        StartAutomation
    }

    /* renamed from: k7.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0119b {
        Regular,
        Flash,
        SHFW
    }

    public b(byte b8, byte b9, byte b10, byte[] bArr, a aVar, EnumC0119b bVar) {
        this.f7369f = bArr;
        this.f7366c = b8;
        this.f7367d = b9;
        this.f7368e = b10;
        this.f7364a = aVar;
        this.f7365b = bVar;
    }

    public b(byte[] bArr, a aVar, EnumC0119b bVar) {
        this.f7369f = bArr;
        this.f7364a = aVar;
        this.f7365b = bVar;
    }

    public byte a() {
        return this.f7368e;
    }

    public byte[] b() {
        return this.f7369f;
    }

    public byte c() {
        return this.f7367d;
    }

    public a d() {
        return this.f7364a;
    }

    public EnumC0119b e() {
        return this.f7365b;
    }

    public byte f() {
        return this.f7366c;
    }

    public boolean g() {
        return this.f7370g;
    }
}
