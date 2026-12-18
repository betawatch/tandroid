// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class xb1 implements w86, Serializable {
    public static final Object NO_RECEIVER = wb1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient w86 reflected;
    private final String signature;

    public xb1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // w86
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // w86
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public w86 compute() {
        w86 w86Var = this.reflected;
        if (w86Var != null) {
            return w86Var;
        }
        w86 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public w86 computeReflected() {
        po9.a.getClass();
        return this;
    }

    @Override // v86
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public x86 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return po9.a(cls);
        }
        po9.a.getClass();
        return new s98(cls);
    }

    @Override // w86
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract w86 getReflected();

    @Override // w86
    public b96 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // w86
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // w86
    public c96 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // w86
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // w86
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // w86
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
