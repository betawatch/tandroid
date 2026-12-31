// default package

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ yu(t11 t11Var, bf[] bfVarArr, int i, Uri uri, Context context, boolean z) {
        this.d = t11Var;
        this.e = bfVarArr;
        this.b = i;
        this.f = uri;
        this.g = context;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                pm.h3(new qu((l) obj4, tLObject, this.b, (tcd) obj3, (z77) obj2, this.c, (String) obj));
                break;
            default:
                pm.h3(new qu((t11) obj4, (bf[]) obj3, tLObject, this.b, (Uri) obj2, (Context) obj, this.c));
                break;
        }
    }

    public /* synthetic */ yu(l lVar, int i, tcd tcdVar, z77 z77Var, boolean z, String str) {
        this.d = lVar;
        this.b = i;
        this.e = tcdVar;
        this.f = z77Var;
        this.c = z;
        this.g = str;
    }
}
