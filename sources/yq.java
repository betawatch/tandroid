// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yq implements er, DialogInterface.OnClickListener {
    public je a;
    public zq b;
    public CharSequence c;
    public final /* synthetic */ fr d;

    public yq(fr frVar) {
        this.d = frVar;
    }

    @Override // er
    public final boolean a() {
        je jeVar = this.a;
        if (jeVar != null) {
            return jeVar.isShowing();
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
        je jeVar = this.a;
        if (jeVar != null) {
            jeVar.dismiss();
            this.a = null;
        }
    }

    @Override // er
    public final CharSequence e() {
        return this.c;
    }

    @Override // er
    public final Drawable f() {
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
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // er
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // er
    public final void l(int i, int i2) {
        if (this.b == null) {
            return;
        }
        fr frVar = this.d;
        ee eeVar = new ee(frVar.getPopupContext(), (byte) 0);
        qd qdVar = (qd) eeVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            qdVar.d = charSequence;
        }
        zq zqVar = this.b;
        int selectedItemPosition = frVar.getSelectedItemPosition();
        qdVar.i = zqVar;
        qdVar.j = this;
        qdVar.m = selectedItemPosition;
        qdVar.l = true;
        je a0 = eeVar.a0();
        this.a = a0;
        AlertController$RecycleListView alertController$RecycleListView = a0.f.e;
        wq.d(alertController$RecycleListView, i);
        wq.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override // er
    public final int m() {
        return 0;
    }

    @Override // er
    public final void n(ListAdapter listAdapter) {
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
