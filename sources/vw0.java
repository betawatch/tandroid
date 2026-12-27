// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vw0(y71 y71Var, d01[] d01VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = y71Var;
        this.e = d01VarArr;
        this.b = i;
        this.f = tLObject;
        this.d = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.f;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                an.h3(new pv((hy0) obj4, (String) obj, tLObject, tL_error, this.b, (cy0) obj2, (ey0) obj3));
                break;
            case 1:
                an.h3(new og(tLObject, this.b, (df) obj4, (Context) obj, (bqd) obj2, (io5) obj3));
                break;
            case 2:
                an.h3(new og(obj4, this.b, tLObject, obj, obj2, obj3, (byte) 5));
                break;
            case 3:
                an.h3(new pv(tL_error, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (cr1) obj3));
                break;
            case 4:
                an.h3(new pv((df) obj4, (e31) obj, tLObject, this.b, (Activity) obj2, (TLRPC.TL_inputGroupCallSlug) obj3, tL_error));
                break;
            case 5:
                String str = LaunchActivity.I1;
                an.h3(new pv((m28) obj4, tLObject, obj2, (TLObject) tL_error, obj3, this.b, (String) obj, (byte) 10));
                break;
            case 6:
                String str2 = LaunchActivity.I1;
                an.h3(new pv((LaunchActivity) obj4, tL_error, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (fc6) obj3, this.b, (String) obj));
                break;
            case 7:
                String str3 = LaunchActivity.I1;
                an.h3(new pv((LaunchActivity) obj4, tL_error, tLObject, this.b, (df) obj2, (fc6) obj3, (String) obj));
                break;
            case 8:
                an.h3(new pv((ce7) obj4, this.b, (ArrayList) obj, (dv6) obj2, tL_error, tLObject, (wp7) obj3));
                break;
            case 9:
                an.h3(new og((Object) tLObject, this.b, (TLObject) obj4, obj, obj2, obj3, (byte) 9));
                break;
            case 10:
                an.h3(new og(obj4, obj, this.b, (Object) tLObject, obj2, obj3, (byte) 10));
                break;
            case 11:
                an.h3(new og((y71) obj4, tLObject, (d01[]) obj, (bqd) obj2, this.b, (g2d) obj3));
                break;
            case 12:
                an.h3(new ek7(obj4, obj2, this.b, obj3, obj, (byte) 29));
                break;
            case 13:
                an.h3(new pv((df) obj4, tLObject, this.b, (TLRPC.Document) obj, tL_error, this.e, (igd) obj3));
                break;
            default:
                an.h3(new og((nqb) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                break;
        }
    }

    public /* synthetic */ vw0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ vw0(y71 y71Var, d01[] d01VarArr, bqd bqdVar, int i, g2d g2dVar) {
        this.a = (byte) 11;
        this.c = y71Var;
        this.d = d01VarArr;
        this.e = bqdVar;
        this.b = i;
        this.f = g2dVar;
    }

    public /* synthetic */ vw0(nqb nqbVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = nqbVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public /* synthetic */ vw0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ vw0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ vw0(LaunchActivity launchActivity, int i, df dfVar, fc6 fc6Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = dfVar;
        this.f = fc6Var;
        this.d = str;
    }

    public /* synthetic */ vw0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
