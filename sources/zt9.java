// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class zt9 implements dv9 {
    public final /* synthetic */ bu9 a;

    public zt9(bu9 bu9Var) {
        this.a = bu9Var;
    }

    @Override // dv9
    public final void onRejoinRequested() {
        hl.d3(new j99(this, (byte) 21));
    }

    @Override // dv9
    public final void onStreamChannels(ArrayList arrayList) {
        hl.d3(new fp9(this, arrayList, (byte) 14));
    }
}
