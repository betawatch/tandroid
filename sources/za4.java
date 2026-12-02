// default package

import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
