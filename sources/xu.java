// default package

import android.content.Context;
import android.net.Uri;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ xu(e21 e21Var, ze[] zeVarArr, int i, Uri uri, Context context, boolean z) {
        this.d = e21Var;
        this.e = zeVarArr;
        this.b = i;
        this.f = uri;
        this.g = context;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                nm.h3(new ru((l) obj4, tLObject, this.b, (d5d) obj3, (dc7) obj2, this.c, (String) obj));
                break;
            default:
                nm.h3(new ru((e21) obj4, (ze[]) obj3, tLObject, this.b, (Uri) obj2, (Context) obj, this.c));
                break;
        }
    }

    public /* synthetic */ xu(l lVar, int i, d5d d5dVar, dc7 dc7Var, boolean z, String str) {
        this.d = lVar;
        this.b = i;
        this.e = d5dVar;
        this.f = dc7Var;
        this.c = z;
        this.g = str;
    }
}
