// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class wc1 implements ea6, Serializable {
    public static final Object NO_RECEIVER = vc1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient ea6 reflected;
    private final String signature;

    public wc1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // ea6
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // ea6
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public ea6 compute() {
        ea6 ea6Var = this.reflected;
        if (ea6Var != null) {
            return ea6Var;
        }
        ea6 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public ea6 computeReflected() {
        iq9.a.getClass();
        return this;
    }

    @Override // da6
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public fa6 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return iq9.a(cls);
        }
        iq9.a.getClass();
        return new hb8(cls);
    }

    @Override // ea6
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract ea6 getReflected();

    @Override // ea6
    public ja6 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // ea6
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // ea6
    public ka6 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // ea6
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // ea6
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // ea6
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
