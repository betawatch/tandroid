// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z4d extends xe9 {
    public xvc E;
    public final /* synthetic */ WallpapersListActivity F;
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public boolean f = true;
    public String h;
    public String n;
    public String r;
    public int s;
    public int w;
    public boolean x;
    public String y;

    public z4d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.F = wallpapersListActivity;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f != 2;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = xz6.o(this.n, " ", str, new StringBuilder("#color"));
        }
        xvc xvcVar = this.E;
        if (xvcVar != null) {
            am.r(xvcVar);
            this.E = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        HashMap hashMap = this.e;
        ArrayList arrayList = this.d;
        WallpapersListActivity wallpapersListActivity = this.F;
        if (isEmpty) {
            arrayList.clear();
            hashMap.clear();
            this.f = true;
            this.h = null;
            if (this.s != 0) {
                i = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i).cancelRequest(this.s, true);
                this.s = 0;
            }
            wallpapersListActivity.L.c();
        } else {
            wallpapersListActivity.L.b();
            if (z) {
                arrayList.clear();
                hashMap.clear();
                this.f = true;
                F(str, "", true);
                this.h = str;
                f();
            } else {
                xvc xvcVar2 = new xvc(this, str, (byte) 24);
                this.E = xvcVar2;
                am.g3(xvcVar2, 500L);
            }
        }
        f();
    }

    public final void F(String str, String str2, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = this.s;
        WallpapersListActivity wallpapersListActivity = this.F;
        if (i10 != 0) {
            i9 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i9).cancelRequest(this.s, true);
            this.s = 0;
        }
        this.y = str;
        i = ((e) wallpapersListActivity).currentAccount;
        li7 s1 = li7.s1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject c2 = s1.c2(li7.s1(i2).s3);
        if (!(c2 instanceof TLRPC.User)) {
            if (!z || this.x) {
                return;
            }
            this.x = true;
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            i7 = ((e) wallpapersListActivity).currentAccount;
            tL_contacts_resolveUsername.username = li7.s1(i7).s3;
            i8 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i8).sendRequest(tL_contacts_resolveUsername, new lu9(this, (byte) 27));
            return;
        }
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.query = j10.i("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        tL_messages_getInlineBotResults.bot = li7.s1(i3).q1((TLRPC.User) c2);
        tL_messages_getInlineBotResults.offset = str2;
        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(tL_messages_getInlineBotResults, new o32(this, i11, (byte) 10));
        i5 = ((e) wallpapersListActivity).currentAccount;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
        int i12 = this.s;
        i6 = ((e) wallpapersListActivity).classGuid;
        connectionsManager.bindRequestToGuid(i12, i6);
    }

    @Override // df9
    public final int b() {
        if (TextUtils.isEmpty(this.h)) {
            return 2;
        }
        return (int) Math.ceil(this.d.size() / this.F.O);
    }

    @Override // df9
    public final int d(int i) {
        if (TextUtils.isEmpty(this.h)) {
            return i == 0 ? 2 : 1;
        }
        return 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((ab5) view).setText(jh6.M0(2131745471, null));
                return;
            }
            return;
        }
        y3d y3dVar = (y3d) view;
        WallpapersListActivity wallpapersListActivity = this.F;
        int i3 = i * wallpapersListActivity.O;
        ArrayList arrayList = this.d;
        int ceil = (int) Math.ceil(arrayList.size() / wallpapersListActivity.O);
        byte b = wallpapersListActivity.O;
        y3dVar.d(b, i3 == 0, i3 / b == ceil - 1);
        for (int i4 = 0; i4 < wallpapersListActivity.O; i4++) {
            int i5 = i3 + i4;
            y3dVar.e(i5 < arrayList.size() ? arrayList.get(i5) : null, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v5, types: [ab5] */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, ye9, zwb] */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        y32 y32Var;
        byte b = 2;
        byte b2 = 1;
        Context context = this.c;
        if (i != 0) {
            y32Var = null;
            if (i == 1) {
                ?? zwbVar = new zwb(context, 0 == true ? 1 : 0, (byte) 14);
                zwbVar.setItemAnimator(null);
                zwbVar.setLayoutAnimation(null);
                xs xsVar = new xs((byte) 20);
                zwbVar.setPadding(am.M(7.0f), 0, am.M(7.0f), 0);
                zwbVar.setClipToPadding(false);
                xsVar.i1(0);
                zwbVar.setLayoutManager(xsVar);
                zwbVar.setAdapter(new wy0(this, (byte) 12));
                zwbVar.setOnItemClickListener(new p4d(this, b2));
                y32Var = zwbVar;
            } else if (i == 2) {
                y32Var = new ab5(context, null);
            }
        } else {
            y32Var = new y32(this, context, b);
            y32Var.setTag(-33024);
        }
        if (i == 1) {
            y32Var.setLayoutParams(new lf9(-1, am.M(60.0f)));
        } else {
            y32Var.setLayoutParams(new lf9(-1, -2));
        }
        return new ie9(y32Var);
    }
}
