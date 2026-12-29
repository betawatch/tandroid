// default package

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wt extends z2 {
    public final transient byte h;

    public wt() {
        super(ir2.c(12));
        seh.b(3, "expectedValuesPerKey");
        this.h = (byte) 3;
    }

    @Override // z2
    public final Collection m() {
        return new ArrayList(this.h);
    }
}
