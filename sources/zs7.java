// default package

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zs7 extends e implements b32, fq7 {
    public int H;
    public int I;
    public int J;
    public xs7 K;
    public boolean L;
    public final SparseArray M;
    public x72 N;
    public long O;
    public int P;
    public xs7 Q;
    public f12 R;
    public Ringtone S;
    public long T;
    public int U;
    public int V;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public a89 d;
    public xc e;
    public final ave f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public zs7(Bundle bundle, ave aveVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.J = 100;
        this.M = new SparseArray();
        this.P = -1;
        this.T = 0L;
        this.f = aveVar;
    }

    public static void l0(View view, int i, int i2) {
        if (view instanceof j13) {
            j13 j13Var = (j13) view;
            for (int i3 = 0; i3 < j13Var.getChildCount(); i3++) {
                View childAt = j13Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof mm2) {
                        mm2 mm2Var = (mm2) imageView.getDrawable();
                        Drawable drawable = mm2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = mm2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String m0(dsb dsbVar, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        return (!TextUtils.isEmpty(str) || dsbVar == null) ? str : md6.a0("SoundNameEmpty", null, 2131744769, md6.u(dsbVar.date, true));
    }

    @Override // b32
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        dsb dsbVar;
        dsb dsbVar2;
        setHasOwnBackground(true);
        byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ye0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new wq1(this, context, (byte) 3));
        if (this.O == 0) {
            int i = this.P;
            if (i == 1) {
                this.simpleActionBar.setTitle(md6.M0(2131747400, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(md6.M0(2131747401, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(md6.M0(2131747402, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(md6.M0(2131747398, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(md6.M0(2131747399, null));
            }
        } else {
            this.N = new x72(context, null, false, this.f);
            if (this.O >= 0) {
                w8d b2 = getMessagesController().b2(Long.valueOf(this.O));
                if (b2 != null) {
                    this.N.setUserAvatar(b2);
                    this.simpleActionBar.setTitle(wu2.m(0, b2.first_name, b2.last_name));
                }
            } else if (this.T != 0) {
                xvb g = getMessagesController().m4.g(-this.O, this.T);
                dp4.p(this.N.getAvatarImageView(), g, false, true, this.f);
                this.simpleActionBar.setTitle(g.title);
            } else {
                jlb O0 = getMessagesController().O0(Long.valueOf(-this.O));
                this.N.setChatAvatar(O0);
                this.simpleActionBar.setTitle(O0.title);
            }
            this.simpleActionBar.setSubtitle(md6.M0(2131747403, null));
            pm.F2(this.N.e);
            this.simpleActionBar.addView(this.N.e, f2i.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        yja B = this.simpleActionBar.B();
        B.c(2, R.drawable.msg_forward, pm.M(54.0f), md6.M0(2131744982, null));
        B.c(1, R.drawable.msg_delete, pm.M(54.0f), md6.M0(2131751521, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a89 a89Var = new a89(context, null);
        this.d = a89Var;
        a89Var.z1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, f2i.c(-1.0f, -1));
        byte b3 = 17;
        xc xcVar = new xc(this, b3);
        this.e = xcVar;
        xcVar.C(true);
        this.d.setAdapter(this.e);
        ((wb3) this.d.getItemAnimator()).m = false;
        ((wb3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new h66());
        this.d.setOnItemClickListener(new k0(this, context, b3));
        this.d.setOnItemLongClickListener(new ws7(this, b));
        getMediaDataController().D0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().D0.e.size(); i2++) {
            hm9 hm9Var = (hm9) getMediaDataController().D0.e.get(i2);
            xs7 xs7Var = new xs7();
            int i3 = this.J;
            this.J = i3 + 1;
            xs7Var.c = i3;
            xs7Var.a = true;
            xs7Var.d = hm9Var.c;
            dsb dsbVar3 = hm9Var.a;
            String str = dsbVar3.file_name_fixed;
            xs7Var.f = str;
            xs7Var.e = dsbVar3;
            xs7Var.f = m0(dsbVar3, str);
            xs7Var.g = hm9Var.b;
            xs7 xs7Var2 = this.Q;
            if (xs7Var2 != null && (dsbVar = xs7Var2.e) != null && (dsbVar2 = hm9Var.a) != null && dsbVar.id == dsbVar2.id) {
                this.Q = null;
                this.K = xs7Var;
            }
            this.a.add(xs7Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        xs7 xs7Var3 = new xs7();
        int i4 = this.J;
        this.J = i4 + 1;
        xs7Var3.c = i4;
        xs7Var3.f = md6.M0(2131747687, null);
        this.b.add(xs7Var3);
        xs7 xs7Var4 = new xs7();
        int i5 = this.J;
        this.J = i5 + 1;
        xs7Var4.c = i5;
        xs7Var4.f = md6.M0(2131751522, null);
        xs7Var4.b = true;
        this.b.add(xs7Var4);
        xs7 xs7Var5 = this.Q;
        if (xs7Var5 != null && xs7Var5.e == null && xs7Var5.g.equals("NoSound")) {
            this.Q = null;
            this.K = xs7Var3;
        }
        xs7 xs7Var6 = this.Q;
        if (xs7Var6 != null && xs7Var6.e == null && xs7Var6.g.equals("Default")) {
            this.Q = null;
            this.K = xs7Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            xs7 xs7Var7 = new xs7();
            int i6 = this.J;
            this.J = i6 + 1;
            xs7Var7.c = i6;
            xs7Var7.f = string;
            xs7Var7.g = str2;
            xs7 xs7Var8 = this.Q;
            if (xs7Var8 != null && xs7Var8.e == null && xs7Var8.g.equals(str2)) {
                this.Q = null;
                this.K = xs7Var7;
            }
            this.b.add(xs7Var7);
        }
        if (getMediaDataController().D0.f && this.K == null) {
            this.K = xs7Var4;
            this.L = true;
        }
        p0();
        p0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        dsb dsbVar;
        dsb dsbVar2;
        if (i == jq7.n5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((xs7) arrayList.get(i3)).d), (xs7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().D0.e.size(); i4++) {
                hm9 hm9Var = (hm9) getMediaDataController().D0.e.get(i4);
                xs7 xs7Var = new xs7();
                xs7 xs7Var2 = (xs7) hashMap.get(Integer.valueOf(hm9Var.c));
                if (xs7Var2 != null) {
                    if (xs7Var2 == this.K) {
                        this.K = xs7Var;
                    }
                    xs7Var.c = xs7Var2.c;
                } else {
                    int i5 = this.J;
                    this.J = i5 + 1;
                    xs7Var.c = i5;
                }
                xs7Var.a = true;
                xs7Var.d = hm9Var.c;
                dsb dsbVar3 = hm9Var.a;
                if (dsbVar3 != null) {
                    name = dsbVar3.file_name_fixed;
                    xs7Var.f = name;
                } else {
                    name = new File(hm9Var.b).getName();
                    xs7Var.f = name;
                }
                dsb dsbVar4 = hm9Var.a;
                xs7Var.e = dsbVar4;
                xs7Var.f = m0(dsbVar4, name);
                xs7Var.g = hm9Var.b;
                xs7 xs7Var3 = this.Q;
                if (xs7Var3 != null && (dsbVar = xs7Var3.e) != null && (dsbVar2 = hm9Var.a) != null && dsbVar.id == dsbVar2.id) {
                    this.Q = null;
                    this.K = xs7Var;
                }
                arrayList.add(xs7Var);
            }
            p0();
            this.e.f();
            if (getMediaDataController().D0.f && this.K == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.Q = null;
                    this.K = (xs7) arrayList2.get(0);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        return this.f;
    }

    @Override // b32
    public final void h(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().p2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(jq7.n5, new Object[0]);
    }

    public final void i0(xs7 xs7Var) {
        int i = xs7Var.c;
        SparseArray sparseArray = this.M;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(xs7Var.c);
        } else if (!xs7Var.a) {
            return;
        } else {
            sparseArray.put(xs7Var.c, xs7Var);
        }
        n0();
        xc xcVar = this.e;
        xcVar.m(0, ((zs7) xcVar.d).h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.M.clear();
        xc xcVar = this.e;
        xcVar.m(0, ((zs7) xcVar.d).h);
        n0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r11.exists() == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0(Context context, View view, int i) {
        zs7 zs7Var;
        Context context2;
        File file;
        if (i == this.s) {
            zs7Var = this;
            context2 = context;
            f12 f12Var = new f12(context2, zs7Var, false, false, true, this.f);
            zs7Var.R = f12Var;
            f12Var.R0 = true;
            f12Var.E2.setVisibility(8);
            f12Var.y2.setText(md6.M0(2131752044, null));
            zs7Var.R.v0();
            zs7Var.R.show();
        } else {
            zs7Var = this;
            context2 = context;
        }
        if (view instanceof ys7) {
            ys7 ys7Var = (ys7) view;
            if (zs7Var.simpleActionBar.N() || ys7Var.e == null) {
                zs7Var.i0(ys7Var.e);
                return;
            }
            Ringtone ringtone = zs7Var.S;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                xs7 xs7Var = ys7Var.e;
                if (xs7Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    zs7Var.S = ringtone2;
                    ringtone2.play();
                } else {
                    String str = xs7Var.g;
                    if (str != null && !xs7Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(ys7Var.e.g));
                        ringtone3.setStreamType(4);
                        zs7Var.S = ringtone3;
                        ringtone3.play();
                    } else if (xs7Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(ys7Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            sc4 fileLoader = zs7Var.getFileLoader();
                            dsb dsbVar = ys7Var.e.e;
                            fileLoader.getClass();
                            file = sc4.L(dsbVar);
                        }
                        if (file == null || !file.exists()) {
                            sc4 fileLoader2 = zs7Var.getFileLoader();
                            dsb dsbVar2 = ys7Var.e.e;
                            fileLoader2.a0(dsbVar2, dsbVar2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            zs7Var.S = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
            zs7Var.Q = null;
            zs7Var.K = ys7Var.e;
            zs7Var.L = true;
            xc xcVar = zs7Var.e;
            xcVar.m(0, ((zs7) xcVar.d).h);
        }
    }

    public final void n0() {
        SparseArray sparseArray = this.M;
        int size = sparseArray.size();
        sja sjaVar = this.simpleActionBar;
        if (size <= 0) {
            sjaVar.M();
        } else {
            sjaVar.Z(sparseArray.size(), this.simpleActionBar.N());
            this.simpleActionBar.h0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.R == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = jq7.n5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String V0 = pm.V0(intent.getData());
            if (V0 != null) {
                if (V0.startsWith("content://")) {
                    V0 = MediaController.o(-1L, intent.getData(), "mp3");
                }
                if (this.R.y1.d0(new File(V0))) {
                    getMediaDataController().p2(V0);
                    getNotificationCenter().k(i3, new Object[0]);
                    z2 = z;
                }
            }
            z = false;
            z2 = z;
        } else if (intent.getClipData() != null) {
            ClipData clipData = intent.getClipData();
            boolean z3 = false;
            for (int i4 = 0; i4 < clipData.getItemCount(); i4++) {
                Uri uri = clipData.getItemAt(i4).getUri();
                String uri2 = uri.toString();
                if (uri2.startsWith("content://")) {
                    uri2 = MediaController.o(-1L, uri, "mp3");
                }
                if (this.R.y1.d0(new File(uri2))) {
                    getMediaDataController().p2(uri2);
                    getNotificationCenter().k(i3, new Object[0]);
                    z3 = true;
                }
            }
            z2 = z3;
        }
        if (z2) {
            this.R.dismiss();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        String str;
        String str2;
        if (getArguments() != null) {
            this.O = getArguments().getLong("dialog_id", 0L);
            this.T = getArguments().getLong("topic_id", 0L);
            this.P = getArguments().getInt(TeXSymbolParser.TYPE_ATTR, -1);
        }
        long j = this.O;
        if (j != 0) {
            String r = is7.r(j, this.T, false);
            str2 = b50.i("sound_document_id_", r);
            str = b50.i("sound_path_", r);
        } else {
            int i = this.P;
            if (i == 1) {
                str = "GlobalSoundPath";
                str2 = "GlobalSoundDocId";
            } else if (i == 0) {
                str = "GroupSoundPath";
                str2 = "GroupSoundDocId";
            } else if (i == 2) {
                str = "ChannelSoundPath";
                str2 = "ChannelSoundDocId";
            } else if (i == 3) {
                str = "StoriesSoundPath";
                str2 = "StoriesSoundDocId";
            } else {
                if (i != 4 && i != 5) {
                    zi4.h("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        xs7 xs7Var = new xs7();
        this.Q = xs7Var;
        if (j2 != 0) {
            xs7Var.e = new rsb();
            this.Q.e.id = j2;
        } else {
            xs7Var.g = string;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        String str;
        String str2;
        String str3;
        dsb dsbVar;
        super.onFragmentDestroy();
        if (this.K == null || !this.L) {
            return;
        }
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        if (this.O != 0) {
            str = "sound_" + is7.r(this.O, this.T, false);
            str2 = "sound_path_" + is7.r(this.O, this.T, false);
            str3 = "sound_document_id_" + is7.r(this.O, this.T, false);
            edit.putBoolean("sound_enabled_" + is7.r(this.O, this.T, false), true);
        } else {
            int i = this.P;
            if (i == 1) {
                str = "GlobalSound";
                str2 = "GlobalSoundPath";
                str3 = "GlobalSoundDocId";
            } else if (i == 0) {
                str = "GroupSound";
                str2 = "GroupSoundPath";
                str3 = "GroupSoundDocId";
            } else if (i == 2) {
                str = "ChannelSound";
                str2 = "ChannelSoundPath";
                str3 = "ChannelSoundDocId";
            } else if (i == 3) {
                str = "StoriesSound";
                str2 = "StoriesSoundPath";
                str3 = "StoriesSoundDocId";
            } else if (i != 5 && i != 4) {
                zi4.h("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        xs7 xs7Var = this.K;
        if (xs7Var.a && (dsbVar = xs7Var.e) != null) {
            edit.putLong(str3, dsbVar.id);
            edit.putString(str, this.K.f);
            edit.putString(str2, "NoSound");
        } else if (xs7Var.g != null) {
            edit.putString(str, xs7Var.f);
            edit.putString(str2, this.K.g);
            edit.remove(str3);
        } else if (xs7Var.b) {
            edit.putString(str, "Default");
            edit.putString(str2, "Default");
            edit.remove(str3);
        } else {
            edit.putString(str, "NoSound");
            edit.putString(str2, "NoSound");
            edit.remove(str3);
        }
        edit.apply();
        if (this.O != 0) {
            getNotificationsController().i0(this.O, this.T, true);
        } else {
            getNotificationsController().h0(this.P);
            getNotificationCenter().k(jq7.h0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, jq7.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, jq7.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ave aveVar = this.f;
        try {
            int u0 = eve.u0(eve.H6, aveVar);
            int u02 = eve.u0(eve.e7, aveVar);
            if (this.d != null) {
                if (u0 == this.U && u02 == this.V) {
                    return;
                }
                this.U = u0;
                this.V = u02;
                for (int i = 0; i < this.d.getChildCount(); i++) {
                    l0(this.d.getChildAt(i), u0, u02);
                }
                for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                    l0(this.d.S(i2), u0, u02);
                }
                for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                    l0(this.d.Z(i3), u0, u02);
                }
                for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                    l0(this.d.R(i4), u0, u02);
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void p0() {
        this.n = -1;
        this.r = -1;
        this.s = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.h = 1;
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            int i = this.h;
            this.n = i;
            int size = arrayList.size() + i;
            this.h = size;
            this.r = size;
        }
        int i2 = this.h;
        this.s = i2;
        this.h = i2 + 2;
        this.w = i2 + 1;
        ArrayList arrayList2 = this.b;
        if (!arrayList2.isEmpty()) {
            int i3 = this.h;
            int i4 = i3 + 1;
            this.h = i4;
            this.y = i3;
            this.H = i4;
            int size2 = arrayList2.size() + i4;
            this.h = size2;
            this.I = size2;
        }
        int i5 = this.h;
        this.h = i5 + 1;
        this.x = i5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // b32
    public final void Z() {
    }

    @Override // b32
    public final void i(ArrayList arrayList, boolean z, int i, long j) {
    }
}
