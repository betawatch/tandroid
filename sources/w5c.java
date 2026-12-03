// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w5c extends e {
    public u5c a;
    public lc9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    public final void Z(int i) {
        tu7 tu7Var = getNotificationsController().h0;
        tu7Var.getClass();
        String p = eu7.p(this.c, i, true);
        tu7Var.b().edit().remove("notify2_" + p).remove("custom_" + p).remove("notifyuntil_" + p).remove("content_preview_" + p).remove("silent_" + p).remove("stories_" + p).apply();
        TL_account.updateNotifySettings updatenotifysettings = new TL_account.updateNotifySettings();
        updatenotifysettings.settings = new TLRPC.TL_inputPeerNotifySettings();
        TLRPC.TL_inputNotifyForumTopic tL_inputNotifyForumTopic = new TLRPC.TL_inputNotifyForumTopic();
        tL_inputNotifyForumTopic.peer = getMessagesController().j1(this.c);
        tL_inputNotifyForumTopic.top_msg_id = i;
        updatenotifysettings.peer = tL_inputNotifyForumTopic;
        getConnectionsManager().sendRequest(updatenotifysettings, new ng2((byte) 0));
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
        arrayList2.add(new v5c(1, null));
        ArrayList l = getMessagesController().h4.l(-this.c);
        int i = 0;
        if (l != null) {
            int i2 = 0;
            while (i < l.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList2.add(new v5c(2, (TLRPC.TL_forumTopic) l.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new v5c(3, null));
            arrayList2.add(new v5c(4, null));
        }
        arrayList2.add(new v5c(3, null));
        u5c u5cVar = this.a;
        if (u5cVar != null) {
            u5cVar.E(arrayList, arrayList2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new de0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 22));
        this.simpleActionBar.setTitle(of6.M0(2131747626, null));
        lc9 lc9Var = new lc9(context, null);
        this.b = lc9Var;
        lc9Var.y1();
        this.b.setSectionsDrawBackground(true);
        yd3 yd3Var = new yd3();
        yd3Var.C = false;
        yd3Var.m = false;
        this.b.setItemAnimator(yd3Var);
        this.b.setLayoutManager(new u86());
        lc9 lc9Var2 = this.b;
        u5c u5cVar = new u5c(this);
        this.a = u5cVar;
        lc9Var2.setAdapter(u5cVar);
        this.b.setOnItemClickListener(new t5c(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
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
