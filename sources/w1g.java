// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class w1g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y1g b;

    public /* synthetic */ w1g(y1g y1gVar, byte b) {
        this.a = b;
        this.b = y1gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y1g y1gVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y1gVar.getResourceProvider(), y1gVar.getParentActivity());
                alertDialog$Builder.a.X = md6.M0(2131742468, null);
                b50.v(null, 2131747363, alertDialog$Builder, null);
                break;
            default:
                y1gVar.j0();
                break;
        }
    }
}
