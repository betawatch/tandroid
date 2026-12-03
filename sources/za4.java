// default package

import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class za4 extends yx9 {
    public final HashMap e = new HashMap();

    @Override // yx9
    public final vx9 h(Object obj) {
        return (vx9) this.e.get(obj);
    }

    @Override // yx9
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
