// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateNotifySettings;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ycc extends e {
    public wcc a;
    public bi9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    public final void Z(int i) {
        jz7 jz7Var = getNotificationsController().h0;
        jz7Var.getClass();
        String p = vy7.p(this.c, i, true);
        jz7Var.b().edit().remove("notify2_" + p).remove("custom_" + p).remove("notifyuntil_" + p).remove("content_preview_" + p).remove("silent_" + p).remove("stories_" + p).apply();
        TLMethod_account_updateNotifySettings tLMethod_account_updateNotifySettings = new TLMethod_account_updateNotifySettings();
        tLMethod_account_updateNotifySettings.settings = new TLRPC.TL_inputPeerNotifySettings();
        TLRPC.TL_inputNotifyForumTopic tL_inputNotifyForumTopic = new TLRPC.TL_inputNotifyForumTopic();
        tL_inputNotifyForumTopic.peer = getMessagesController().l1(this.c);
        tL_inputNotifyForumTopic.top_msg_id = i;
        tLMethod_account_updateNotifySettings.peer = tL_inputNotifyForumTopic;
        getConnectionsManager().sendRequest(tLMethod_account_updateNotifySettings, new eh2((byte) 0));
    }

    public final void a0() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        if (this.isPaused || this.a == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        }
        arrayList2.clear();
        arrayList2.add(new xcc(1, null));
        ArrayList m = getMessagesController().j4.m(-this.c);
        int i = 0;
        if (m != null) {
            int i2 = 0;
            while (i < m.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList2.add(new xcc(2, (TLRPC.TL_forumTopic) m.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new xcc(3, null));
            arrayList2.add(new xcc(4, null));
        }
        arrayList2.add(new xcc(3, null));
        wcc wccVar = this.a;
        if (wccVar != null) {
            wccVar.E(arrayList, arrayList2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 23));
        this.simpleActionBar.setTitle(wi6.M0(2131747505, null));
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setSectionsDrawBackground(true);
        qe3 qe3Var = new qe3();
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        this.b.setLayoutManager(new cc6());
        bi9 bi9Var2 = this.b;
        wcc wccVar = new wcc(this);
        this.a = wccVar;
        bi9Var2.setAdapter(wccVar);
        this.b.setOnItemClickListener(new vcc(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.c = this.arguments.getLong("dialog_id");
        a0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
