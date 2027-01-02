// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x24 extends e {
    public long a;
    public jlb b;
    public boolean c;
    public boolean d;
    public boolean e;
    public t24 f;
    public bq0 h;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 16));
        this.simpleActionBar.setTitle(md6.M0(2131743332, null));
        FrameLayout frameLayout = new FrameLayout(context);
        t24 t24Var = new t24(this, new i82(this, (byte) 27), new ur3((Object) this, (byte) 9), null);
        this.f = t24Var;
        t24Var.z1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, f2i.e(-1, -1, jq7.D1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.b = getMessagesController().O0(Long.valueOf(-this.a));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
