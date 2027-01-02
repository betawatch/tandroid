// default package

import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu6 b;

    public /* synthetic */ z9a(lu6 lu6Var, byte b) {
        this.a = b;
        this.b = lu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        lu6 lu6Var = this.b;
        switch (b) {
            case 0:
                String str2 = ((bvb) lu6Var.c).text;
                if (str2 == null || !str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = md6.M0(2131751028, null) + "\n" + ((bvb) lu6Var.c).text;
                } else {
                    str = md6.M0(2131754704, null);
                }
                sk.r0((SessionsActivity) lu6Var.d, md6.M0(2131753848, null), str, null);
                break;
            default:
                sk.r0((SessionsActivity) lu6Var.d, md6.M0(2131753848, null), md6.M0(2131751028, null), null);
                break;
        }
    }
}
