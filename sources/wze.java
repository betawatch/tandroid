// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wze implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yze b;

    public /* synthetic */ wze(yze yzeVar, byte b) {
        this.a = b;
        this.b = yzeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yze yzeVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yzeVar.getResourceProvider(), yzeVar.getParentActivity());
                alertDialog$Builder.a.X = qo6.M0(2131742567, null);
                w50.v(null, 2131747396, alertDialog$Builder, null);
                break;
            default:
                yzeVar.l0();
                break;
        }
    }
}
