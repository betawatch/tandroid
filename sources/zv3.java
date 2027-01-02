// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zv3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ ew3 a;

    public zv3(ew3 ew3Var) {
        this.a = ew3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ew3 ew3Var = this.a;
        i7g i7gVar = ew3Var.l1;
        if (ew3Var.D0() && i7gVar.f()) {
            i7gVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
