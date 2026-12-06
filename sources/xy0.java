// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ mkc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ xy0(mkc mkcVar, boolean[] zArr) {
        this.b = mkcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    mkcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    mkcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xy0(boolean[] zArr, mkc mkcVar) {
        this.c = zArr;
        this.b = mkcVar;
    }
}
