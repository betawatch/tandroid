// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class vc1 implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc1 b;

    public /* synthetic */ vc1(xc1 xc1Var, byte b) {
        this.a = b;
        this.b = xc1Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        String str = "MSG_NULL";
        xc1 xc1Var = this.b;
        switch (b) {
            case 0:
                ug4.e("CaptchaController: getTasksClient failure", exc);
                StringBuilder sb = new StringBuilder("RECAPTCHA_FAILED_GETCLIENT_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb.append(str);
                xc1Var.a(sb.toString());
                break;
            default:
                ug4.e("CaptchaController: executeTask failure", exc);
                StringBuilder sb2 = new StringBuilder("RECAPTCHA_FAILED_TASK_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb2.append(str);
                xc1Var.a(sb2.toString());
                break;
        }
    }
}
