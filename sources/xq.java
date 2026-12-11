// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xq implements dr, DialogInterface.OnClickListener {
    public de a;
    public yq b;
    public CharSequence c;
    public final /* synthetic */ er d;

    public xq(er erVar) {
        this.d = erVar;
    }

    @Override // dr
    public final boolean a() {
        de deVar = this.a;
        if (deVar != null) {
            return deVar.isShowing();
        }
        return false;
    }

    @Override // dr
    public final int b() {
        return 0;
    }

    @Override // dr
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // dr
    public final void dismiss() {
        de deVar = this.a;
        if (deVar != null) {
            deVar.dismiss();
            this.a = null;
        }
    }

    @Override // dr
    public final CharSequence e() {
        return this.c;
    }

    @Override // dr
    public final Drawable h() {
        return null;
    }

    @Override // dr
    public final void i(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // dr
    public final void j(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // dr
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // dr
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // dr
    public final void m(int i, int i2) {
        if (this.b == null) {
            return;
        }
        er erVar = this.d;
        pd pdVar = new pd(erVar.getPopupContext(), (byte) 0);
        ad adVar = (ad) pdVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            adVar.d = charSequence;
        }
        yq yqVar = this.b;
        int selectedItemPosition = erVar.getSelectedItemPosition();
        adVar.i = yqVar;
        adVar.j = this;
        adVar.m = selectedItemPosition;
        adVar.l = true;
        de a0 = pdVar.a0();
        this.a = a0;
        AlertController$RecycleListView alertController$RecycleListView = a0.f.e;
        vq.d(alertController$RecycleListView, i);
        vq.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override // dr
    public final int n() {
        return 0;
    }

    @Override // dr
    public final void o(ListAdapter listAdapter) {
        this.b = (yq) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        er erVar = this.d;
        erVar.setSelection(i);
        if (erVar.getOnItemClickListener() != null) {
            erVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }
}
