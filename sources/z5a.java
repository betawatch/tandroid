// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z5a extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public pn9 b;
    public on9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z5a(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    public static String h0(int i) {
        if (i % 1000000 == 0) {
            return (i / 1000000) + " Mbps";
        }
        if (i > 1000000) {
            return String.format(Locale.US, "%.1f Mbps", Float.valueOf(i / 1000000.0f));
        }
        return (i / 1000) + " kbps";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(oo6.M0(2131745546, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 10));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                pn9 pn9Var = new pn9(context, null);
                this.b = pn9Var;
                pn9Var.z1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new vh6());
                this.b.setVerticalScrollBarEnabled(false);
                pn9 pn9Var2 = this.b;
                i50 i50Var = new i50(context, (byte) 1);
                this.c = i50Var;
                pn9Var2.setAdapter(i50Var);
                this.b.setOnItemClickListener(new if9(this, (byte) 5));
                frameLayout.addView(this.b, hyg.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(oo6.M0(2131753872, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                pn9 pn9Var3 = new pn9(context, null);
                this.b = pn9Var3;
                pn9Var3.setSectionsDrawBackground(true);
                this.b.z1();
                this.b.setLayoutManager(new vh6());
                this.b.setVerticalScrollBarEnabled(false);
                pn9 pn9Var4 = this.b;
                i50 i50Var2 = new i50(context, (byte) 0);
                this.c = i50Var2;
                pn9Var4.setAdapter(i50Var2);
                this.b.setOnItemClickListener(new t(this, (byte) 6));
                frameLayout2.addView(this.b, hyg.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        switch (this.a) {
        }
        return this.b;
    }

    public final void i0(int i, CharSequence[] charSequenceArr, ku9 ku9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(i, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.e(charSequenceArr, new ij((Object) this, (Object) ku9Var, (byte) 10));
        showDialog(dfVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        byte b = this.a;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        byte b = this.a;
        return true;
    }
}
