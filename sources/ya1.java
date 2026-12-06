// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ya1 implements o16, Serializable {
    public static final Object NO_RECEIVER = xa1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient o16 reflected;
    private final String signature;

    public ya1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // o16
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // o16
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public o16 compute() {
        o16 o16Var = this.reflected;
        if (o16Var != null) {
            return o16Var;
        }
        o16 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public o16 computeReflected() {
        rf9.a.getClass();
        return this;
    }

    @Override // n16
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public p16 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return rf9.a(cls);
        }
        rf9.a.getClass();
        return new b18(cls);
    }

    @Override // o16
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract o16 getReflected();

    @Override // o16
    public t16 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // o16
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // o16
    public u16 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // o16
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // o16
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // o16
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
