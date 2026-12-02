// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xp implements dq, DialogInterface.OnClickListener {
    public id a;
    public yp b;
    public CharSequence c;
    public final /* synthetic */ eq d;

    public xp(eq eqVar) {
        this.d = eqVar;
    }

    @Override // dq
    public final boolean a() {
        id idVar = this.a;
        if (idVar != null) {
            return idVar.isShowing();
        }
        return false;
    }

    @Override // dq
    public final int b() {
        return 0;
    }

    @Override // dq
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // dq
    public final CharSequence d() {
        return this.c;
    }

    @Override // dq
    public final void dismiss() {
        id idVar = this.a;
        if (idVar != null) {
            idVar.dismiss();
            this.a = null;
        }
    }

    @Override // dq
    public final Drawable f() {
        return null;
    }

    @Override // dq
    public final void i(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // dq
    public final void j(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // dq
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // dq
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // dq
    public final void m(int i, int i2) {
        if (this.b == null) {
            return;
        }
        eq eqVar = this.d;
        dd ddVar = new dd(eqVar.getPopupContext(), (byte) 0);
        pc pcVar = (pc) ddVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            pcVar.d = charSequence;
        }
        yp ypVar = this.b;
        int selectedItemPosition = eqVar.getSelectedItemPosition();
        pcVar.i = ypVar;
        pcVar.j = this;
        pcVar.m = selectedItemPosition;
        pcVar.l = true;
        id b0 = ddVar.b0();
        this.a = b0;
        AlertController$RecycleListView alertController$RecycleListView = b0.f.e;
        vp.d(alertController$RecycleListView, i);
        vp.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override // dq
    public final int n() {
        return 0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        eq eqVar = this.d;
        eqVar.setSelection(i);
        if (eqVar.getOnItemClickListener() != null) {
            eqVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }

    @Override // dq
    public final void p(ListAdapter listAdapter) {
        this.b = (yp) listAdapter;
    }
}
