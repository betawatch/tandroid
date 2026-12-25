// default package

import android.view.KeyEvent;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_toggleUsername;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xl1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xl1(i34 i34Var, boolean z, TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults, String str) {
        this.a = (byte) 4;
        this.c = i34Var;
        this.b = z;
        this.d = tLMethod_messages_getInlineBotResults;
        this.e = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                cn.g3(new zna((KeyEvent.Callback) obj3, tL_error, obj, obj2, this.b, tLObject, (byte) 2));
                break;
            case 1:
                cn.g3(new bo7(obj3, obj, (Object) tLObject, obj2, this.b, (byte) 7));
                break;
            case 2:
                cn.g3(new zna((ud2) obj3, (TLMethod_channels_toggleUsername) obj, tLObject, (TLRPC.TL_username) obj2, this.b, tL_error));
                break;
            case 3:
                cn.g3(new zna((h63) obj3, tLObject, (d81) obj, this.b, (HashSet) obj2, tL_error));
                break;
            case 4:
                cn.g3(new bo7(obj3, (Object) tLObject, this.b, obj, obj2, (byte) 11));
                break;
            case 5:
                cn.g3(new bo7(obj3, obj, this.b, obj2, (Object) tLObject, (byte) 12));
                break;
            case 6:
                cn.g3(new bo7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 13));
                break;
            default:
                cn.g3(new zna((KeyEvent.Callback) obj3, tL_error, obj2, obj, this.b, tLObject, (byte) 14));
                break;
        }
    }

    public /* synthetic */ xl1(ndb ndbVar, tg5 tg5Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = ndbVar;
        this.e = tg5Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public /* synthetic */ xl1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ xl1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
