// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wve implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cwe b;

    public /* synthetic */ wve(cwe cweVar, byte b) {
        this.a = b;
        this.b = cweVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cwe cweVar = this.b;
        switch (b) {
            case 0:
                new dv8((e) cweVar, 11, false).show();
                break;
            default:
                cweVar.e.requestFocus();
                nm.J3(cweVar.e);
                break;
        }
    }
}
