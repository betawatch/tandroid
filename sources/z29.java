// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z29 extends e implements nu7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public FrameLayout a;
    public int a0;
    public ye9 b;
    public boolean b0;
    public x29 c;
    public boolean c0;
    public AnimatorSet d;
    public final ewb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public y29 s;
    public aa2 w;
    public int x;
    public int y;

    public z29(Bundle bundle, ewb ewbVar) {
        super(bundle);
        this.e = ewbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.h7));
        hashSet.add(Integer.valueOf(jwb.g7));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        long j = this.f;
        long j2 = this.h;
        String p = pw7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new v29(this, p));
        ewb ewbVar = this.e;
        aa2 aa2Var = new aa2(context, null, false, ewbVar);
        this.w = aa2Var;
        aa2Var.setOccupyStatusBar(!am.R1());
        if (j >= 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                this.w.setUserAvatar(X1);
                this.simpleActionBar.setTitle(px2.m(0, X1.first_name, X1.last_name));
            }
        } else if (j2 != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().j4.f(-j, j2);
            zr4.q(this.w.getAvatarImageView(), f, false, true, ewbVar);
            this.simpleActionBar.setTitle(f.title);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
            this.w.setChatAvatar(M0);
            this.simpleActionBar.setTitle(M0.title);
        }
        qta qtaVar = this.simpleActionBar;
        if (this.n) {
            qtaVar.setSubtitle(jh6.M0(2131747553, null));
            this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null);
        } else {
            qtaVar.setSubtitle(jh6.M0(2131751643, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        ye9 ye9Var2 = this.b;
        x29 x29Var = new x29(this, context);
        this.c = x29Var;
        ye9Var2.setAdapter(x29Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new xs((byte) 14));
        this.b.setOnItemClickListener(new hs((nu7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ewb getResourceProvider() {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ac2 ac2Var = new ac2(this, (byte) 7);
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.M6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.N6));
        arrayList.add(new jxb(this.b, 0, new Class[]{zic.class}, new String[]{"statusColor"}, (Drawable[]) null, ac2Var, jwb.y6));
        arrayList.add(new jxb(this.b, 0, new Class[]{zic.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ac2Var, jwb.n6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0(String str) {
        this.c0 = true;
        li7.s1(this.currentAccount).Z3.edit().putBoolean("custom_" + str, false).remove("notify2_" + str).apply();
        finishFragment();
        y29 y29Var = this.s;
        if (y29Var != null) {
            y29Var.e();
        }
    }

    public final void o0(int i, int i2, String str) {
        li7.s1(this.currentAccount).Z3.edit().putInt("smart_max_count_" + str, i).putInt("smart_delay_" + str, i2).apply();
        x29 x29Var = this.c;
        if (x29Var != null) {
            x29Var.g(this.J);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        Ringtone ringtone;
        if (i2 != -1 || intent == null) {
            return;
        }
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
        String str = null;
        if (uri != null && (ringtone = RingtoneManager.getRingtone(a.b, uri)) != null) {
            str = i == 13 ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? jh6.M0(2131751558, null) : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? jh6.M0(2131744930, null) : ringtone.getTitle(getParentActivity());
            ringtone.stop();
        }
        SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
        String p = pw7.p(this.f, this.h, false);
        if (i == 12) {
            if (str != null) {
                edit.putString("sound_" + p, str);
                edit.putString("sound_path_" + p, uri.toString());
            } else {
                edit.putString("sound_" + p, "NoSound");
                edit.putString("sound_path_" + p, "NoSound");
            }
            getNotificationsController().f(this.f, this.h);
        } else if (i == 13) {
            if (str != null) {
                edit.putString("ringtone_" + p, str);
                edit.putString("ringtone_path_" + p, uri.toString());
            } else {
                edit.putString("ringtone_" + p, "NoSound");
                edit.putString("ringtone_path_" + p, "NoSound");
            }
        }
        edit.apply();
        x29 x29Var = this.c;
        if (x29Var != null) {
            x29Var.g(i == 13 ? this.S : this.H);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010e  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        int i;
        boolean z;
        long j = this.f;
        if (fi3.D(j)) {
            ArrayList arrayList = getMediaDataController().j1;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                TLRPC.Peer peer = ((TLRPC.TL_topPeer) arrayList.get(i2)).peer;
                if ((peer instanceof TLRPC.TL_peerUser) && peer.user_id == j) {
                    this.b0 = i2 < 5;
                } else {
                    i2++;
                }
            }
        }
        this.a0 = 0;
        boolean z2 = this.n;
        if (z2) {
            this.y = 0;
            this.a0 = 2;
            this.E = 1;
            i = 2;
        } else {
            this.y = -1;
            this.E = -1;
            i = 0;
        }
        int i3 = i + 1;
        this.a0 = i3;
        this.x = i;
        long j2 = this.h;
        if (z2 || j2 != 0) {
            this.a0 = i + 2;
            this.F = i3;
        } else {
            this.F = -1;
        }
        this.Q = -1;
        if (fi3.B(j)) {
            this.G = -1;
        } else {
            int i4 = this.a0;
            this.a0 = i4 + 1;
            this.G = i4;
            if (fi3.D(j)) {
                int i5 = this.a0;
                this.a0 = i5 + 1;
                this.Q = i5;
            }
        }
        int i6 = this.a0;
        this.H = i6;
        this.a0 = i6 + 2;
        this.I = i6 + 1;
        if (fi3.y(j)) {
            int i7 = this.a0;
            this.a0 = i7 + 1;
            this.J = i7;
        } else {
            this.J = -1;
        }
        int i8 = this.a0;
        this.K = i8;
        this.a0 = i8 + 2;
        this.L = i8 + 1;
        if (fi3.y(j)) {
            TLRPC.Chat M0 = li7.s1(this.currentAccount).M0(Long.valueOf(-j));
            if (ve2.T(M0) && !M0.megagroup) {
                z = true;
                if (!fi3.B(j) || z) {
                    this.M = -1;
                    this.N = -1;
                    this.O = -1;
                    this.P = -1;
                } else {
                    int i9 = this.a0;
                    this.M = i9;
                    this.N = i9 + 1;
                    this.O = i9 + 2;
                    this.a0 = i9 + 4;
                    this.P = i9 + 3;
                }
                if (fi3.D(j)) {
                    this.R = -1;
                    this.T = -1;
                    this.S = -1;
                    this.U = -1;
                } else {
                    int i10 = this.a0;
                    this.R = i10;
                    this.T = i10 + 1;
                    this.S = i10 + 2;
                    this.a0 = i10 + 4;
                    this.U = i10 + 3;
                }
                int i11 = this.a0;
                this.V = i11;
                this.W = i11 + 1;
                int i12 = i11 + 3;
                this.a0 = i12;
                this.X = i11 + 2;
                if (z2) {
                    this.Y = i12;
                    this.a0 = i11 + 5;
                    this.Z = i11 + 4;
                } else {
                    this.Y = -1;
                    this.Z = -1;
                }
                boolean x = pw7.n(this.currentAccount).x(this.f, null, false, false);
                if (z2) {
                    SharedPreferences sharedPreferences = li7.s1(this.currentAccount).Z3;
                    String p = pw7.p(j, j2, false);
                    boolean contains = sharedPreferences.contains("notify2_" + p);
                    int g = xz6.g("notify2_", p, sharedPreferences, 0);
                    if (g == 0) {
                        if (contains) {
                            this.r = true;
                        } else {
                            this.r = pw7.n(this.currentAccount).x(this.f, null, false, false);
                        }
                    } else if (g == 1) {
                        this.r = true;
                    } else if (g == 2) {
                        this.r = false;
                    } else {
                        this.r = false;
                    }
                } else {
                    this.r = !x;
                }
                ru7.f(this.currentAccount).b(this, ru7.h0);
                return super.onFragmentCreate();
            }
        }
        z = false;
        if (fi3.B(j)) {
        }
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        if (fi3.D(j)) {
        }
        int i112 = this.a0;
        this.V = i112;
        this.W = i112 + 1;
        int i122 = i112 + 3;
        this.a0 = i122;
        this.X = i112 + 2;
        if (z2) {
        }
        boolean x2 = pw7.n(this.currentAccount).x(this.f, null, false, false);
        if (z2) {
        }
        ru7.f(this.currentAccount).b(this, ru7.h0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = pw7.p(this.f, this.h, false);
            li7.s1(this.currentAccount).Z3.edit().putBoolean("custom_" + p, true).apply();
        }
        ru7.f(this.currentAccount).n(this, ru7.h0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        am.y3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - am.M(42.0f)) / 2) + this.mSystemInsets.b, am.M(6.0f), 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        am.E2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, b1f.e(42, 42, 53));
        }
        am.y3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - am.M(42.0f)) / 2) + this.mSystemInsets.b, am.M(6.0f), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0(Context context, String str, View view, int i) {
        int x0;
        int x02;
        int x03;
        int x04;
        int x05;
        if (view.isEnabled()) {
            int i2 = this.Y;
            ewb ewbVar = this.e;
            final byte b = 0;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                String M0 = jh6.M0(2131745757, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131745758, null);
                alertDialog$Builder.j(jh6.M0(2131745773, null), new t29(this, str));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                showDialog(ceVar);
                TextView textView = (TextView) ceVar.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new hx7(bundle, ewbVar));
                return;
            }
            final byte b2 = 1;
            if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = li7.s1(this.currentAccount).Z3;
                    Uri uri = Settings.System.DEFAULT_NOTIFICATION_URI;
                    String path = uri != null ? uri.getPath() : null;
                    String string = sharedPreferences.getString("ringtone_path_" + str, path);
                    if (string != null && !string.equals("NoSound")) {
                        parcelable = string.equals(path) ? uri : Uri.parse(string);
                    }
                    intent.putExtra("android.intent.extra.ringtone.EXISTING_URI", parcelable);
                    startActivityForResult(intent, 13);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            }
            if (i == this.I) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) { // from class: u29
                    public final /* synthetic */ z29 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        z29 z29Var = this.b;
                        switch (b3) {
                            case 0:
                                x29 x29Var = z29Var.c;
                                if (x29Var != null) {
                                    x29Var.g(z29Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                x29 x29Var2 = z29Var.c;
                                if (x29Var2 != null) {
                                    x29Var2.g(z29Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                x29 x29Var3 = z29Var.c;
                                if (x29Var3 != null) {
                                    x29Var3.g(z29Var.K);
                                    break;
                                }
                                break;
                            default:
                                x29 x29Var4 = z29Var.c;
                                if (x29Var4 != null) {
                                    x29Var4.g(z29Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                };
                Pattern pattern = ck.a;
                long j = this.f;
                showDialog(ck.V(parentActivity, j, this.h, j != 0 ? xz6.n(j, "vibrate_") : "vibrate_messages", runnable, this.e));
                return;
            }
            final byte b3 = 3;
            if (i == this.F) {
                ftb ftbVar = (ftb) view;
                boolean z = !ftbVar.e.h;
                this.r = z;
                ftbVar.setChecked(z);
                int childCount = this.b.getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < childCount; i3++) {
                    ie9 ie9Var = (ie9) this.b.U(this.b.getChildAt(i3));
                    int i4 = ie9Var.f;
                    View view2 = ie9Var.a;
                    int b4 = ie9Var.b();
                    if (b4 != this.F && b4 != this.Y) {
                        if (i4 == 0) {
                            ((yk5) view2).a(arrayList, this.r);
                        } else if (i4 == 1) {
                            ((avb) view2).a(arrayList, this.r);
                        } else if (i4 == 2) {
                            ((rtb) view2).c(arrayList, this.r);
                        } else if (i4 == 3) {
                            ((htb) view2).a(arrayList, this.r);
                        } else if (i4 == 4) {
                            ((ga9) view2).b(arrayList, this.r);
                        } else if (i4 == 7 && b4 == this.G) {
                            ((ftb) view2).e(arrayList, this.r);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                AnimatorSet animatorSet = this.d;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.d = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.d.addListener(new w29(this, b));
                this.d.setDuration(150L);
                this.d.start();
                return;
            }
            if (i == this.G) {
                ftb ftbVar2 = (ftb) view;
                Switch r3 = ftbVar2.e;
                li7.s1(this.currentAccount).Z3.edit().putBoolean(j10.i("content_preview_", str), !r3.h).apply();
                ftbVar2.setChecked(!r3.h);
                return;
            }
            if (i == this.T) {
                showDialog(ck.V(getParentActivity(), this.f, this.h, j10.i("calls_vibrate_", str), new Runnable(this) { // from class: u29
                    public final /* synthetic */ z29 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b2;
                        z29 z29Var = this.b;
                        switch (b32) {
                            case 0:
                                x29 x29Var = z29Var.c;
                                if (x29Var != null) {
                                    x29Var.g(z29Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                x29 x29Var2 = z29Var.c;
                                if (x29Var2 != null) {
                                    x29Var2.g(z29Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                x29 x29Var3 = z29Var.c;
                                if (x29Var3 != null) {
                                    x29Var3.g(z29Var.K);
                                    break;
                                }
                                break;
                            default:
                                x29 x29Var4 = z29Var.c;
                                if (x29Var4 != null) {
                                    x29Var4.g(z29Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i == this.K) {
                showDialog(ck.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: u29
                    public final /* synthetic */ z29 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = r2;
                        z29 z29Var = this.b;
                        switch (b32) {
                            case 0:
                                x29 x29Var = z29Var.c;
                                if (x29Var != null) {
                                    x29Var.g(z29Var.I);
                                    break;
                                }
                                break;
                            case 1:
                                x29 x29Var2 = z29Var.c;
                                if (x29Var2 != null) {
                                    x29Var2.g(z29Var.T);
                                    break;
                                }
                                break;
                            case 2:
                                x29 x29Var3 = z29Var.c;
                                if (x29Var3 != null) {
                                    x29Var3.g(z29Var.K);
                                    break;
                                }
                                break;
                            default:
                                x29 x29Var4 = z29Var.c;
                                if (x29Var4 != null) {
                                    x29Var4.g(z29Var.W);
                                    break;
                                }
                                break;
                        }
                    }
                }, this.e));
                return;
            }
            if (i != this.J) {
                if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(ck.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) { // from class: u29
                            public final /* synthetic */ z29 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                z29 z29Var = this.b;
                                switch (b32) {
                                    case 0:
                                        x29 x29Var = z29Var.c;
                                        if (x29Var != null) {
                                            x29Var.g(z29Var.I);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        x29 x29Var2 = z29Var.c;
                                        if (x29Var2 != null) {
                                            x29Var2.g(z29Var.T);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        x29 x29Var3 = z29Var.c;
                                        if (x29Var3 != null) {
                                            x29Var3.g(z29Var.K);
                                            break;
                                        }
                                        break;
                                    default:
                                        x29 x29Var4 = z29Var.c;
                                        if (x29Var4 != null) {
                                            x29Var4.g(z29Var.W);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, this.e));
                        return;
                    }
                    return;
                }
                if (i == this.N) {
                    li7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 1).apply();
                    ((ga9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((ga9) findViewWithTag).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.O) {
                    li7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 2).apply();
                    ((ga9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((ga9) findViewWithTag2).a(false, true);
                        return;
                    }
                    return;
                }
                if (i == this.Q) {
                    ftb ftbVar3 = (ftb) view;
                    boolean z2 = ftbVar3.e.h;
                    boolean z3 = !z2;
                    ftbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
                    if (!this.b0 || z2) {
                        edit.putBoolean("stories_" + str, z3);
                    } else {
                        edit.remove("stories_" + str);
                    }
                    edit.apply();
                    getNotificationsController().c0(this.f, this.h, true);
                    return;
                }
                return;
            }
            if (getParentActivity() != null) {
                SharedPreferences sharedPreferences2 = li7.s1(this.currentAccount).Z3;
                int g = xz6.g("smart_max_count_", str, sharedPreferences2, 2);
                int g2 = xz6.g("smart_delay_", str, sharedPreferences2, ru7.J2);
                r9 = g != 0 ? g : (byte) 2;
                Activity parentActivity2 = getParentActivity();
                t29 t29Var = new t29(this, str);
                Pattern pattern2 = ck.a;
                if (parentActivity2 != null) {
                    int i5 = jwb.j5;
                    if (ewbVar != null) {
                        x0 = ewbVar.g(i5);
                        x02 = ewbVar.g(jwb.h5);
                        ewbVar.g(jwb.yj);
                        ewbVar.g(jwb.Cj);
                        ewbVar.g(jwb.E8);
                        ewbVar.g(jwb.G8);
                        ewbVar.g(jwb.i6);
                        x03 = ewbVar.g(jwb.Hi);
                        x04 = ewbVar.g(jwb.Di);
                        x05 = ewbVar.g(jwb.Fi);
                    } else {
                        x0 = jwb.x0(null, i5, false);
                        x02 = jwb.x0(null, jwb.h5, false);
                        jwb.x0(null, jwb.yj, false);
                        jwb.x0(null, jwb.Cj, false);
                        jwb.x0(null, jwb.E8, false);
                        jwb.x0(null, jwb.G8, false);
                        jwb.x0(null, jwb.i6, false);
                        x03 = jwb.x0(null, jwb.Hi, false);
                        x04 = jwb.x0(null, jwb.Di, false);
                        x05 = jwb.x0(null, jwb.Fi, false);
                    }
                    int i6 = x04;
                    int i7 = x05;
                    xhd xhdVar = new xhd(parentActivity2, ewbVar);
                    ((vy0) xhdVar.a).u0 = false;
                    mj mjVar = new mj(parentActivity2, ewbVar);
                    mjVar.setMinValue(0);
                    mjVar.setMaxValue(10);
                    mjVar.setTextColor(x0);
                    mjVar.setValue(r9 - 1);
                    mjVar.setWrapSelectorWheel(false);
                    mjVar.setFormatter(new e((byte) 28));
                    nj njVar = new nj(parentActivity2, ewbVar);
                    njVar.setMinValue(0);
                    njVar.setMaxValue(10);
                    njVar.setTextColor(x0);
                    njVar.setValue((g2 / 60) - 1);
                    njVar.setWrapSelectorWheel(false);
                    njVar.setFormatter(new e((byte) 29));
                    ox7 ox7Var = new ox7(parentActivity2, ewbVar);
                    ox7Var.setMinValue(0);
                    ox7Var.setMaxValue(0);
                    ox7Var.setTextColor(x0);
                    ox7Var.setValue(0);
                    ox7Var.setWrapSelectorWheel(false);
                    ox7Var.setFormatter(new ug(b));
                    ti tiVar = new ti(parentActivity2, mjVar, njVar, ox7Var, (byte) 5);
                    tiVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity2);
                    tiVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(parentActivity2);
                    textView2.setText(jh6.M0(2131747779, null));
                    textView2.setTextColor(x0);
                    ku2.s(textView2, 1, 20.0f);
                    frameLayout.addView(textView2, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new r8((byte) 5));
                    LinearLayout linearLayout = new LinearLayout(parentActivity2);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    tiVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    zb zbVar = new zb(parentActivity2, (byte) 5);
                    linearLayout.addView(mjVar, b1f.l(0.4f, 0, ru7.s4));
                    linearLayout.addView(ox7Var, b1f.p(0, -2, 0.2f, 16));
                    linearLayout.addView(njVar, b1f.l(0.4f, 0, ru7.s4));
                    zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                    zbVar.setGravity(17);
                    zbVar.setTextColor(x03);
                    zbVar.setTextSize(1, 14.0f);
                    zbVar.setTypeface(am.o());
                    int M = am.M(8.0f);
                    zbVar.setBackgroundDrawable(jwb.i0(M, M, M, M, i6, i7, i7));
                    zbVar.setText(jh6.M0(2131753852, null));
                    tiVar.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
                    ug ugVar = new ug((byte) 18);
                    mjVar.setOnValueChangedListener(ugVar);
                    njVar.setOnValueChangedListener(ugVar);
                    zbVar.setOnClickListener(new vg((Object) mjVar, (Object) njVar, (Object) t29Var, (Object) xhdVar, (byte) 0));
                    vy0 vy0Var = (vy0) xhdVar.a;
                    vy0Var.N = tiVar;
                    vy0Var.show();
                    vy0Var.o0(x02);
                    vy0Var.G(x02);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
