// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w4f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a5f b;

    public /* synthetic */ w4f(a5f a5fVar, byte b) {
        this.a = b;
        this.b = a5fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a5f a5fVar = this.b;
        switch (b) {
            case 0:
                new gn8((e) a5fVar, 11, false).show();
                break;
            default:
                a5fVar.e.requestFocus();
                pm.J3(a5fVar.e);
                break;
        }
    }
}
