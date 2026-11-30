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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vr7 extends e implements p32, ap7 {
    public int E;
    public int F;
    public int G;
    public tr7 H;
    public boolean I;
    public final SparseArray J;
    public l82 K;
    public long L;
    public int M;
    public tr7 N;
    public s12 O;
    public Ringtone P;
    public long Q;
    public int R;
    public int S;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public l99 d;
    public ox0 e;
    public final kqb f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public vr7(Bundle bundle, kqb kqbVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.G = 100;
        this.J = new SparseArray();
        this.M = -1;
        this.Q = 0L;
        this.f = kqbVar;
    }

    public static void d0(View view, int i, int i2) {
        if (view instanceof o23) {
            o23 o23Var = (o23) view;
            for (int i3 = 0; i3 < o23Var.getChildCount(); i3++) {
                View childAt = o23Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof in2) {
                        in2 in2Var = (in2) imageView.getDrawable();
                        Drawable drawable = in2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = in2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String e0(TLRPC.Document document, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        return (!TextUtils.isEmpty(str) || document == null) ? str : sc6.a0("SoundNameEmpty", null, 2131744998, sc6.u(document.date, true));
    }

    public final void a0(tr7 tr7Var) {
        int i = tr7Var.c;
        SparseArray sparseArray = this.J;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(tr7Var.c);
        } else if (!tr7Var.a) {
            return;
        } else {
            sparseArray.put(tr7Var.c, tr7Var);
        }
        f0();
        ox0 ox0Var = this.e;
        ox0Var.l(0, ((vr7) ox0Var.d).h);
    }

    public final void b0() {
        this.J.clear();
        ox0 ox0Var = this.e;
        ox0Var.l(0, ((vr7) ox0Var.d).h);
        f0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r11.exists() == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0(Context context, View view, int i) {
        vr7 vr7Var;
        Context context2;
        File file;
        if (i == this.s) {
            vr7Var = this;
            context2 = context;
            s12 s12Var = new s12(context2, vr7Var, false, false, true, this.f);
            vr7Var.O = s12Var;
            s12Var.H1 = true;
            s12Var.u3.setVisibility(8);
            s12Var.g3.setText(sc6.M0(2131752078, null));
            vr7Var.O.a1();
            vr7Var.O.show();
        } else {
            vr7Var = this;
            context2 = context;
        }
        if (view instanceof ur7) {
            ur7 ur7Var = (ur7) view;
            if (vr7Var.simpleActionBar.z() || ur7Var.e == null) {
                vr7Var.a0(ur7Var.e);
                return;
            }
            Ringtone ringtone = vr7Var.P;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                tr7 tr7Var = ur7Var.e;
                if (tr7Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    vr7Var.P = ringtone2;
                    ringtone2.play();
                } else {
                    String str = tr7Var.g;
                    if (str != null && !tr7Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(ur7Var.e.g));
                        ringtone3.setStreamType(4);
                        vr7Var.P = ringtone3;
                        ringtone3.play();
                    } else if (tr7Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(ur7Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            tc4 fileLoader = vr7Var.getFileLoader();
                            TLRPC.Document document = ur7Var.e.e;
                            fileLoader.getClass();
                            file = tc4.J(document);
                        }
                        if (file == null || !file.exists()) {
                            tc4 fileLoader2 = vr7Var.getFileLoader();
                            TLRPC.Document document2 = ur7Var.e.e;
                            fileLoader2.Y(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            vr7Var.P = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
            vr7Var.N = null;
            vr7Var.H = ur7Var.e;
            vr7Var.I = true;
            ox0 ox0Var = vr7Var.e;
            ox0Var.l(0, ((vr7) ox0Var.d).h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sr7(this, context));
        byte b = 5;
        if (this.L == 0) {
            int i = this.M;
            if (i == 1) {
                this.simpleActionBar.setTitle(sc6.M0(2131747587, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(sc6.M0(2131747588, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(sc6.M0(2131747589, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(sc6.M0(2131747585, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(sc6.M0(2131747586, null));
            }
        } else {
            this.K = new l82(context, null, false, this.f);
            if (this.L >= 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
                if (X1 != null) {
                    this.K.setUserAvatar(X1);
                    this.simpleActionBar.setTitle(uv2.m(0, X1.first_name, X1.last_name));
                }
            } else if (this.Q != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(-this.L, this.Q);
                pp4.q(this.K.getAvatarImageView(), f, false, true, this.f);
                this.simpleActionBar.setTitle(f.title);
            } else {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L));
                this.K.setChatAvatar(M0);
                this.simpleActionBar.setTitle(M0.title);
            }
            this.simpleActionBar.setSubtitle(sc6.M0(2131747590, null));
            gl.C2(this.K.e);
            this.simpleActionBar.addView(this.K.e, que.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        coa r = this.simpleActionBar.r();
        r.c(2, R.drawable.msg_forward, gl.M(54.0f), sc6.M0(2131745179, null));
        r.c(1, R.drawable.msg_delete, gl.M(54.0f), sc6.M0(2131751555, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.d = l99Var;
        l99Var.u1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, que.c(-1.0f, -1));
        ox0 ox0Var = new ox0(this, b);
        this.e = ox0Var;
        ox0Var.C(true);
        this.d.setAdapter(this.e);
        ((ic3) this.d.getItemAnimator()).m = false;
        ((ic3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new a66());
        this.d.setOnItemClickListener(new l0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new gn6(this, (byte) 22));
        getMediaDataController().A0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().A0.e.size(); i2++) {
            fp9 fp9Var = (fp9) getMediaDataController().A0.e.get(i2);
            tr7 tr7Var = new tr7();
            int i3 = this.G;
            this.G = i3 + 1;
            tr7Var.c = i3;
            tr7Var.a = true;
            tr7Var.d = fp9Var.c;
            TLRPC.Document document3 = fp9Var.a;
            String str = document3.file_name_fixed;
            tr7Var.f = str;
            tr7Var.e = document3;
            tr7Var.f = e0(document3, str);
            tr7Var.g = fp9Var.b;
            tr7 tr7Var2 = this.N;
            if (tr7Var2 != null && (document = tr7Var2.e) != null && (document2 = fp9Var.a) != null && document.id == document2.id) {
                this.N = null;
                this.H = tr7Var;
            }
            this.a.add(tr7Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        tr7 tr7Var3 = new tr7();
        int i4 = this.G;
        this.G = i4 + 1;
        tr7Var3.c = i4;
        tr7Var3.f = sc6.M0(2131747874, null);
        this.b.add(tr7Var3);
        tr7 tr7Var4 = new tr7();
        int i5 = this.G;
        this.G = i5 + 1;
        tr7Var4.c = i5;
        tr7Var4.f = sc6.M0(2131751556, null);
        tr7Var4.b = true;
        this.b.add(tr7Var4);
        tr7 tr7Var5 = this.N;
        if (tr7Var5 != null && tr7Var5.e == null && tr7Var5.g.equals("NoSound")) {
            this.N = null;
            this.H = tr7Var3;
        }
        tr7 tr7Var6 = this.N;
        if (tr7Var6 != null && tr7Var6.e == null && tr7Var6.g.equals("Default")) {
            this.N = null;
            this.H = tr7Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            tr7 tr7Var7 = new tr7();
            int i6 = this.G;
            this.G = i6 + 1;
            tr7Var7.c = i6;
            tr7Var7.f = string;
            tr7Var7.g = str2;
            tr7 tr7Var8 = this.N;
            if (tr7Var8 != null && tr7Var8.e == null && tr7Var8.g.equals(str2)) {
                this.N = null;
                this.H = tr7Var7;
            }
            this.b.add(tr7Var7);
        }
        if (getMediaDataController().A0.f && this.H == null) {
            this.H = tr7Var4;
            this.I = true;
        }
        g0();
        g0();
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == ep7.h5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((tr7) arrayList.get(i3)).d), (tr7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().A0.e.size(); i4++) {
                fp9 fp9Var = (fp9) getMediaDataController().A0.e.get(i4);
                tr7 tr7Var = new tr7();
                tr7 tr7Var2 = (tr7) hashMap.get(Integer.valueOf(fp9Var.c));
                if (tr7Var2 != null) {
                    if (tr7Var2 == this.H) {
                        this.H = tr7Var;
                    }
                    tr7Var.c = tr7Var2.c;
                } else {
                    int i5 = this.G;
                    this.G = i5 + 1;
                    tr7Var.c = i5;
                }
                tr7Var.a = true;
                tr7Var.d = fp9Var.c;
                TLRPC.Document document3 = fp9Var.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    tr7Var.f = name;
                } else {
                    name = new File(fp9Var.b).getName();
                    tr7Var.f = name;
                }
                TLRPC.Document document4 = fp9Var.a;
                tr7Var.e = document4;
                tr7Var.f = e0(document4, name);
                tr7Var.g = fp9Var.b;
                tr7 tr7Var3 = this.N;
                if (tr7Var3 != null && (document = tr7Var3.e) != null && (document2 = fp9Var.a) != null && document.id == document2.id) {
                    this.N = null;
                    this.H = tr7Var;
                }
                arrayList.add(tr7Var);
            }
            g0();
            this.e.f();
            if (getMediaDataController().A0.f && this.H == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.N = null;
                    this.H = (tr7) arrayList2.get(0);
                }
            }
        }
    }

    public final void f0() {
        SparseArray sparseArray = this.J;
        int size = sparseArray.size();
        vna vnaVar = this.simpleActionBar;
        if (size <= 0) {
            vnaVar.y();
        } else {
            vnaVar.H(sparseArray.size(), this.simpleActionBar.z());
            this.simpleActionBar.L();
        }
    }

    public final void g0() {
        this.n = -1;
        this.r = -1;
        this.s = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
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
            this.E = i4;
            int size2 = arrayList2.size() + i4;
            this.h = size2;
            this.F = size2;
        }
        int i5 = this.h;
        this.h = i5 + 1;
        this.x = i5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kqb getResourceProvider() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // p32
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().o2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(ep7.h5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.O == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = ep7.h5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String T0 = gl.T0(intent.getData());
            if (T0 != null) {
                if (T0.startsWith("content://")) {
                    T0 = MediaController.q(-1L, intent.getData(), "mp3");
                }
                if (this.O.j2.P(new File(T0))) {
                    getMediaDataController().o2(T0);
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
                    uri2 = MediaController.q(-1L, uri, "mp3");
                }
                if (this.O.j2.P(new File(uri2))) {
                    getMediaDataController().o2(uri2);
                    getNotificationCenter().k(i3, new Object[0]);
                    z3 = true;
                }
            }
            z2 = z3;
        }
        if (z2) {
            this.O.dismiss();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        String str;
        String str2;
        if (getArguments() != null) {
            this.L = getArguments().getLong("dialog_id", 0L);
            this.Q = getArguments().getLong("topic_id", 0L);
            this.M = getArguments().getInt(TeXSymbolParser.TYPE_ATTR, -1);
        }
        long j = this.L;
        if (j != 0) {
            String p = dr7.p(j, this.Q, false);
            str2 = b00.i("sound_document_id_", p);
            str = b00.i("sound_path_", p);
        } else {
            int i = this.M;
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
                    uj4.l("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        tr7 tr7Var = new tr7();
        this.N = tr7Var;
        if (j2 != 0) {
            tr7Var.e = new TLRPC.TL_document();
            this.N.e.id = j2;
        } else {
            tr7Var.g = string;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        String str;
        String str2;
        String str3;
        TLRPC.Document document;
        super.onFragmentDestroy();
        if (this.H == null || !this.I) {
            return;
        }
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        if (this.L != 0) {
            str = "sound_" + dr7.p(this.L, this.Q, false);
            str2 = "sound_path_" + dr7.p(this.L, this.Q, false);
            str3 = "sound_document_id_" + dr7.p(this.L, this.Q, false);
            edit.putBoolean("sound_enabled_" + dr7.p(this.L, this.Q, false), true);
        } else {
            int i = this.M;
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
                uj4.l("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        tr7 tr7Var = this.H;
        if (tr7Var.a && (document = tr7Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.H.f);
            edit.putString(str2, "NoSound");
        } else if (tr7Var.g != null) {
            edit.putString(str, tr7Var.f);
            edit.putString(str2, this.H.g);
            edit.remove(str3);
        } else if (tr7Var.b) {
            edit.putString(str, "Default");
            edit.putString(str2, "Default");
            edit.remove(str3);
        } else {
            edit.putString(str, "NoSound");
            edit.putString(str2, "NoSound");
            edit.remove(str3);
        }
        edit.apply();
        if (this.L != 0) {
            getNotificationsController().c0(this.L, this.Q, true);
        } else {
            getNotificationsController().b0(this.M);
            getNotificationCenter().k(ep7.f0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, ep7.h5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, ep7.h5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        kqb kqbVar = this.f;
        try {
            int v0 = pqb.v0(pqb.N6, kqbVar);
            int v02 = pqb.v0(pqb.k7, kqbVar);
            if (this.d != null) {
                if (v0 == this.R && v02 == this.S) {
                    return;
                }
                this.R = v0;
                this.S = v02;
                for (int i = 0; i < this.d.getChildCount(); i++) {
                    d0(this.d.getChildAt(i), v0, v02);
                }
                for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                    d0(this.d.Q(i2), v0, v02);
                }
                for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                    d0(this.d.X(i3), v0, v02);
                }
                for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                    d0(this.d.P(i4), v0, v02);
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // p32
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // p32
    public final void R() {
    }

    @Override // p32
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
