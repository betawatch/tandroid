// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zq implements fr, DialogInterface.OnClickListener {
    public fe a;
    public ar b;
    public CharSequence c;
    public final /* synthetic */ gr d;

    public zq(gr grVar) {
        this.d = grVar;
    }

    @Override // fr
    public final boolean a() {
        fe feVar = this.a;
        if (feVar != null) {
            return feVar.isShowing();
        }
        return false;
    }

    @Override // fr
    public final int b() {
        return 0;
    }

    @Override // fr
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // fr
    public final void dismiss() {
        fe feVar = this.a;
        if (feVar != null) {
            feVar.dismiss();
            this.a = null;
        }
    }

    @Override // fr
    public final CharSequence e() {
        return this.c;
    }

    @Override // fr
    public final Drawable f() {
        return null;
    }

    @Override // fr
    public final void h(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // fr
    public final void i(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // fr
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // fr
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // fr
    public final void l(int i, int i2) {
        if (this.b == null) {
            return;
        }
        gr grVar = this.d;
        rd rdVar = new rd(grVar.getPopupContext());
        bd bdVar = (bd) rdVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            bdVar.d = charSequence;
        }
        ar arVar = this.b;
        int selectedItemPosition = grVar.getSelectedItemPosition();
        bdVar.i = arVar;
        bdVar.j = this;
        bdVar.m = selectedItemPosition;
        bdVar.l = true;
        fe f0 = rdVar.f0();
        this.a = f0;
        AlertController$RecycleListView alertController$RecycleListView = f0.f.e;
        xq.d(alertController$RecycleListView, i);
        xq.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override // fr
    public final int m() {
        return 0;
    }

    @Override // fr
    public final void n(ListAdapter listAdapter) {
        this.b = (ar) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        gr grVar = this.d;
        grVar.setSelection(i);
        if (grVar.getOnItemClickListener() != null) {
            grVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }
}
