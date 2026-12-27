// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xr implements ds, DialogInterface.OnClickListener {
    public ef a;
    public yr b;
    public CharSequence c;
    public final /* synthetic */ es d;

    public xr(es esVar) {
        this.d = esVar;
    }

    @Override // ds
    public final boolean a() {
        ef efVar = this.a;
        if (efVar != null) {
            return efVar.isShowing();
        }
        return false;
    }

    @Override // ds
    public final int b() {
        return 0;
    }

    @Override // ds
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // ds
    public final void dismiss() {
        ef efVar = this.a;
        if (efVar != null) {
            efVar.dismiss();
            this.a = null;
        }
    }

    @Override // ds
    public final CharSequence e() {
        return this.c;
    }

    @Override // ds
    public final Drawable g() {
        return null;
    }

    @Override // ds
    public final void h(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // ds
    public final void i(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // ds
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // ds
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // ds
    public final void m(int i, int i2) {
        if (this.b == null) {
            return;
        }
        es esVar = this.d;
        re reVar = new re(esVar.getPopupContext());
        ce ceVar = (ce) reVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            ceVar.d = charSequence;
        }
        yr yrVar = this.b;
        int selectedItemPosition = esVar.getSelectedItemPosition();
        ceVar.i = yrVar;
        ceVar.j = this;
        ceVar.m = selectedItemPosition;
        ceVar.l = true;
        ef f0 = reVar.f0();
        this.a = f0;
        AlertController$RecycleListView alertController$RecycleListView = f0.f.e;
        vr.d(alertController$RecycleListView, i);
        vr.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override // ds
    public final int n() {
        return 0;
    }

    @Override // ds
    public final void o(ListAdapter listAdapter) {
        this.b = (yr) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        es esVar = this.d;
        esVar.setSelection(i);
        if (esVar.getOnItemClickListener() != null) {
            esVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }
}
