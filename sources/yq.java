// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yq implements er, DialogInterface.OnClickListener {
    public ee a;
    public zq b;
    public CharSequence c;
    public final /* synthetic */ fr d;

    public yq(fr frVar) {
        this.d = frVar;
    }

    @Override // er
    public final boolean a() {
        ee eeVar = this.a;
        if (eeVar != null) {
            return eeVar.isShowing();
        }
        return false;
    }

    @Override // er
    public final int b() {
        return 0;
    }

    @Override // er
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // er
    public final void dismiss() {
        ee eeVar = this.a;
        if (eeVar != null) {
            eeVar.dismiss();
            this.a = null;
        }
    }

    @Override // er
    public final CharSequence e() {
        return this.c;
    }

    @Override // er
    public final Drawable g() {
        return null;
    }

    @Override // er
    public final void h(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // er
    public final void i(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // er
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // er
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // er
    public final void m(int i, int i2) {
        if (this.b == null) {
            return;
        }
        fr frVar = this.d;
        qd qdVar = new qd(frVar.getPopupContext(), (byte) 0);
        bd bdVar = (bd) qdVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            bdVar.d = charSequence;
        }
        zq zqVar = this.b;
        int selectedItemPosition = frVar.getSelectedItemPosition();
        bdVar.i = zqVar;
        bdVar.j = this;
        bdVar.m = selectedItemPosition;
        bdVar.l = true;
        ee Z = qdVar.Z();
        this.a = Z;
        AlertController$RecycleListView alertController$RecycleListView = Z.f.e;
        wq.d(alertController$RecycleListView, i);
        wq.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override // er
    public final int n() {
        return 0;
    }

    @Override // er
    public final void o(ListAdapter listAdapter) {
        this.b = (zq) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        fr frVar = this.d;
        frVar.setSelection(i);
        if (frVar.getOnItemClickListener() != null) {
            frVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }
}
