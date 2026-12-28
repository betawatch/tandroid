// default package

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wt extends z2 {
    public final transient byte h;

    public wt() {
        super(hr2.c(12));
        ebh.b(3, "expectedValuesPerKey");
        this.h = (byte) 3;
    }

    @Override // z2
    public final Collection m() {
        return new ArrayList(this.h);
    }
}
