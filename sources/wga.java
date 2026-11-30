// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wga implements et3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ hq7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ wga(hq7 hq7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = hq7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // et3
    public final void a(pta ptaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                ((dia) hq7Var).L0((gia) view, iArr, f / 1000.0f);
                break;
            default:
                ((lha) hq7Var).d.L0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
