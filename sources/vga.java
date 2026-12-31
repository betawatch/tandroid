// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vga implements qu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ ss7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ vga(ss7 ss7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = ss7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // qu3
    public final void a(ata ataVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                ((bia) ss7Var).F0((eia) view, iArr, f / 1000.0f);
                break;
            default:
                ((kha) ss7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
