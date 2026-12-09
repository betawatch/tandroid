// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xq implements dr, DialogInterface.OnClickListener {
    public ee a;
    public yq b;
    public CharSequence c;
    public final /* synthetic */ er d;

    public xq(er erVar) {
        this.d = erVar;
    }

    @Override // dr
    public final boolean a() {
        ee eeVar = this.a;
        if (eeVar != null) {
            return eeVar.isShowing();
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
        ee eeVar = this.a;
        if (eeVar != null) {
            eeVar.dismiss();
            this.a = null;
        }
    }

    @Override // dr
    public final CharSequence f() {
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
        qd qdVar = new qd(erVar.getPopupContext(), (byte) 0);
        bd bdVar = (bd) qdVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            bdVar.d = charSequence;
        }
        yq yqVar = this.b;
        int selectedItemPosition = erVar.getSelectedItemPosition();
        bdVar.i = yqVar;
        bdVar.j = this;
        bdVar.m = selectedItemPosition;
        bdVar.l = true;
        ee a0 = qdVar.a0();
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
