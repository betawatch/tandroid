// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class w0a implements e2a {
    public final /* synthetic */ x0a a;

    public w0a(x0a x0aVar) {
        this.a = x0aVar;
    }

    @Override // e2a
    public final void onRejoinRequested() {
        bm.g3(new gx9(this, (byte) 5));
    }

    @Override // e2a
    public final void onStreamChannels(ArrayList arrayList) {
        bm.g3(new ay9(this, arrayList, (byte) 7));
    }
}
