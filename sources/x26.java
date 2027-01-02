// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x26 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ x26(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                rd7 rd7Var = (rd7) obj3;
                o11 o11Var = (o11) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                w8d b2 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : rd7Var.b2(l);
                int i = this.b;
                if (b2 != null && !hif.D(b2)) {
                    launchActivity.Y(i, b2, this.c, o11Var);
                    break;
                } else {
                    if (o11Var != null) {
                        o11Var.b();
                    }
                    if (b2 == null) {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            dja.u(null, 2131747670, d41.b0(R), null);
                            break;
                        }
                    } else {
                        launchActivity.n0(i, b2.id, null);
                        break;
                    }
                }
                break;
            default:
                Context context = (Context) obj3;
                ave aveVar = (ave) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new mpa(context, aveVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
        }
    }
}
