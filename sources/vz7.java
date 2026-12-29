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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vz7 extends e implements s42, ax7 {
    public int H;
    public int I;
    public int J;
    public tz7 K;
    public boolean L;
    public final SparseArray M;
    public v92 N;
    public long O;
    public int P;
    public tz7 Q;
    public w22 R;
    public Ringtone S;
    public long T;
    public int U;
    public int V;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public ch9 d;
    public vc e;
    public final ule f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public vz7(Bundle bundle, ule uleVar) {
        super(bundle);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.J = 100;
        this.M = new SparseArray();
        this.P = -1;
        this.T = 0L;
        this.f = uleVar;
    }

    public static void n0(View view, int i, int i2) {
        if (view instanceof b43) {
            b43 b43Var = (b43) view;
            for (int i3 = 0; i3 < b43Var.getChildCount(); i3++) {
                View childAt = b43Var.getChildAt(i3);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    if (imageView.getDrawable() instanceof wo2) {
                        wo2 wo2Var = (wo2) imageView.getDrawable();
                        Drawable drawable = wo2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = wo2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
                        }
                        childAt.invalidate();
                    }
                }
            }
        }
    }

    public static String o0(TLRPC.Document document, String str) {
        int lastIndexOf;
        if (str != null && (lastIndexOf = str.lastIndexOf(46)) != -1) {
            str = str.substring(0, lastIndexOf);
        }
        return (!TextUtils.isEmpty(str) || document == null) ? str : fj6.a0("SoundNameEmpty", null, 2131744772, fj6.u(document.date, true));
    }

    @Override // s42
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("audio/mpeg");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.Document document;
        TLRPC.Document document2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sz7(this, context));
        if (this.O == 0) {
            int i = this.P;
            if (i == 1) {
                this.simpleActionBar.setTitle(fj6.M0(2131747400, null));
            } else if (i == 0) {
                this.simpleActionBar.setTitle(fj6.M0(2131747401, null));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(fj6.M0(2131747402, null));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(fj6.M0(2131747398, null));
            } else if (i == 5 || i == 4) {
                this.simpleActionBar.setTitle(fj6.M0(2131747399, null));
            }
        } else {
            this.N = new v92(context, null, false, this.f);
            if (this.O >= 0) {
                k2d b2 = getMessagesController().b2(Long.valueOf(this.O));
                if (b2 != null) {
                    this.N.setUserAvatar(b2);
                    this.simpleActionBar.setTitle(jx2.m(0, b2.first_name, b2.last_name));
                }
            } else if (this.T != 0) {
                TLRPC.TL_forumTopic g = getMessagesController().m4.g(-this.O, this.T);
                lt4.p(this.N.getAvatarImageView(), g, false, true, this.f);
                this.simpleActionBar.setTitle(g.title);
            } else {
                bxb O0 = getMessagesController().O0(Long.valueOf(-this.O));
                this.N.setChatAvatar(O0);
                this.simpleActionBar.setTitle(O0.title);
            }
            this.simpleActionBar.setSubtitle(fj6.M0(2131747403, null));
            nm.F2(this.N.e);
            this.simpleActionBar.addView(this.N.e, euh.d(42, 42.0f, 5, 0.0f, 0.0f, 8.0f, 0.0f));
        }
        mva B = this.simpleActionBar.B();
        B.c(2, R.drawable.msg_forward, nm.M(54.0f), fj6.M0(2131744982, null));
        B.c(1, R.drawable.msg_delete, nm.M(54.0f), fj6.M0(2131751521, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.d = ch9Var;
        ch9Var.z1();
        this.d.setSectionsDrawBackground(true);
        frameLayout.addView(this.d, euh.c(-1.0f, -1));
        vc vcVar = new vc(this, (byte) 13);
        this.e = vcVar;
        vcVar.C(true);
        this.d.setAdapter(this.e);
        ((re3) this.d.getItemAnimator()).m = false;
        ((re3) this.d.getItemAnimator()).C = false;
        this.d.setLayoutManager(new xb6());
        this.d.setOnItemClickListener(new k0(this, context, (byte) 17));
        this.d.setOnItemLongClickListener(new b96(this, (byte) 28));
        getMediaDataController().D0.g(false);
        this.a.clear();
        this.b.clear();
        for (int i2 = 0; i2 < getMediaDataController().D0.e.size(); i2++) {
            nw9 nw9Var = (nw9) getMediaDataController().D0.e.get(i2);
            tz7 tz7Var = new tz7();
            int i3 = this.J;
            this.J = i3 + 1;
            tz7Var.c = i3;
            tz7Var.a = true;
            tz7Var.d = nw9Var.c;
            TLRPC.Document document3 = nw9Var.a;
            String str = document3.file_name_fixed;
            tz7Var.f = str;
            tz7Var.e = document3;
            tz7Var.f = o0(document3, str);
            tz7Var.g = nw9Var.b;
            tz7 tz7Var2 = this.Q;
            if (tz7Var2 != null && (document = tz7Var2.e) != null && (document2 = nw9Var.a) != null && document.id == document2.id) {
                this.Q = null;
                this.K = tz7Var;
            }
            this.a.add(tz7Var);
        }
        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
        ringtoneManager.setType(2);
        Cursor cursor = ringtoneManager.getCursor();
        tz7 tz7Var3 = new tz7();
        int i4 = this.J;
        this.J = i4 + 1;
        tz7Var3.c = i4;
        tz7Var3.f = fj6.M0(2131747687, null);
        this.b.add(tz7Var3);
        tz7 tz7Var4 = new tz7();
        int i5 = this.J;
        this.J = i5 + 1;
        tz7Var4.c = i5;
        tz7Var4.f = fj6.M0(2131751522, null);
        tz7Var4.b = true;
        this.b.add(tz7Var4);
        tz7 tz7Var5 = this.Q;
        if (tz7Var5 != null && tz7Var5.e == null && tz7Var5.g.equals("NoSound")) {
            this.Q = null;
            this.K = tz7Var3;
        }
        tz7 tz7Var6 = this.Q;
        if (tz7Var6 != null && tz7Var6.e == null && tz7Var6.g.equals("Default")) {
            this.Q = null;
            this.K = tz7Var4;
        }
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String str2 = cursor.getString(2) + "/" + cursor.getString(0);
            tz7 tz7Var7 = new tz7();
            int i6 = this.J;
            this.J = i6 + 1;
            tz7Var7.c = i6;
            tz7Var7.f = string;
            tz7Var7.g = str2;
            tz7 tz7Var8 = this.Q;
            if (tz7Var8 != null && tz7Var8.e == null && tz7Var8.g.equals(str2)) {
                this.Q = null;
                this.K = tz7Var7;
            }
            this.b.add(tz7Var7);
        }
        if (getMediaDataController().D0.f && this.K == null) {
            this.K = tz7Var4;
            this.L = true;
        }
        q0();
        q0();
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        String name;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (i == ex7.n5) {
            HashMap hashMap = new HashMap();
            int i3 = 0;
            while (true) {
                arrayList = this.a;
                if (i3 >= arrayList.size()) {
                    break;
                }
                hashMap.put(Integer.valueOf(((tz7) arrayList.get(i3)).d), (tz7) arrayList.get(i3));
                i3++;
            }
            arrayList.clear();
            for (int i4 = 0; i4 < getMediaDataController().D0.e.size(); i4++) {
                nw9 nw9Var = (nw9) getMediaDataController().D0.e.get(i4);
                tz7 tz7Var = new tz7();
                tz7 tz7Var2 = (tz7) hashMap.get(Integer.valueOf(nw9Var.c));
                if (tz7Var2 != null) {
                    if (tz7Var2 == this.K) {
                        this.K = tz7Var;
                    }
                    tz7Var.c = tz7Var2.c;
                } else {
                    int i5 = this.J;
                    this.J = i5 + 1;
                    tz7Var.c = i5;
                }
                tz7Var.a = true;
                tz7Var.d = nw9Var.c;
                TLRPC.Document document3 = nw9Var.a;
                if (document3 != null) {
                    name = document3.file_name_fixed;
                    tz7Var.f = name;
                } else {
                    name = new File(nw9Var.b).getName();
                    tz7Var.f = name;
                }
                TLRPC.Document document4 = nw9Var.a;
                tz7Var.e = document4;
                tz7Var.f = o0(document4, name);
                tz7Var.g = nw9Var.b;
                tz7 tz7Var3 = this.Q;
                if (tz7Var3 != null && (document = tz7Var3.e) != null && (document2 = nw9Var.a) != null && document.id == document2.id) {
                    this.Q = null;
                    this.K = tz7Var;
                }
                arrayList.add(tz7Var);
            }
            q0();
            this.e.f();
            if (getMediaDataController().D0.f && this.K == null) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() > 0) {
                    this.Q = null;
                    this.K = (tz7) arrayList2.get(0);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ule getResourceProvider() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(tz7 tz7Var) {
        int i = tz7Var.c;
        SparseArray sparseArray = this.M;
        if (sparseArray.get(i) != null) {
            sparseArray.remove(tz7Var.c);
        } else if (!tz7Var.a) {
            return;
        } else {
            sparseArray.put(tz7Var.c, tz7Var);
        }
        p0();
        vc vcVar = this.e;
        vcVar.m(0, ((vz7) vcVar.d).h);
    }

    public final void l0() {
        this.M.clear();
        vc vcVar = this.e;
        vcVar.m(0, ((vz7) vcVar.d).h);
        p0();
    }

    @Override // s42
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            getMediaDataController().p2((String) arrayList.get(i2));
        }
        getNotificationCenter().k(ex7.n5, new Object[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r11.exists() == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(Context context, View view, int i) {
        vz7 vz7Var;
        Context context2;
        File file;
        if (i == this.s) {
            vz7Var = this;
            context2 = context;
            w22 w22Var = new w22(context2, vz7Var, false, false, true, this.f);
            vz7Var.R = w22Var;
            w22Var.R0 = true;
            w22Var.E2.setVisibility(8);
            w22Var.y2.setText(fj6.M0(2131752044, null));
            vz7Var.R.v0();
            vz7Var.R.show();
        } else {
            vz7Var = this;
            context2 = context;
        }
        if (view instanceof uz7) {
            uz7 uz7Var = (uz7) view;
            if (vz7Var.simpleActionBar.N() || uz7Var.e == null) {
                vz7Var.k0(uz7Var.e);
                return;
            }
            Ringtone ringtone = vz7Var.S;
            if (ringtone != null) {
                ringtone.stop();
            }
            try {
                tz7 tz7Var = uz7Var.e;
                if (tz7Var.b) {
                    Ringtone ringtone2 = RingtoneManager.getRingtone(context2.getApplicationContext(), RingtoneManager.getDefaultUri(2));
                    ringtone2.setStreamType(4);
                    vz7Var.S = ringtone2;
                    ringtone2.play();
                } else {
                    String str = tz7Var.g;
                    if (str != null && !tz7Var.a) {
                        Ringtone ringtone3 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(uz7Var.e.g));
                        ringtone3.setStreamType(4);
                        vz7Var.S = ringtone3;
                        ringtone3.play();
                    } else if (tz7Var.a) {
                        if (!TextUtils.isEmpty(str)) {
                            file = new File(uz7Var.e.g);
                        }
                        file = null;
                        if (file == null) {
                            pg4 fileLoader = vz7Var.getFileLoader();
                            TLRPC.Document document = uz7Var.e.e;
                            fileLoader.getClass();
                            file = pg4.L(document);
                        }
                        if (file == null || !file.exists()) {
                            pg4 fileLoader2 = vz7Var.getFileLoader();
                            TLRPC.Document document2 = uz7Var.e.e;
                            fileLoader2.a0(document2, document2, 3, 0);
                        } else {
                            Ringtone ringtone4 = RingtoneManager.getRingtone(context2.getApplicationContext(), Uri.parse(file.toString()));
                            ringtone4.setStreamType(4);
                            vz7Var.S = ringtone4;
                            ringtone4.play();
                        }
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
            vz7Var.Q = null;
            vz7Var.K = uz7Var.e;
            vz7Var.L = true;
            vc vcVar = vz7Var.e;
            vcVar.m(0, ((vz7) vcVar.d).h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i != 21 || intent == null || this.R == null) {
            return;
        }
        Uri data = intent.getData();
        int i3 = ex7.n5;
        boolean z = true;
        boolean z2 = false;
        if (data != null) {
            String V0 = nm.V0(intent.getData());
            if (V0 != null) {
                if (V0.startsWith("content://")) {
                    V0 = MediaController.o(-1L, intent.getData(), "mp3");
                }
                if (this.R.y1.e0(new File(V0))) {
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
                if (this.R.y1.e0(new File(uri2))) {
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
            String p = dz7.p(j, this.T, false);
            str2 = h50.i("sound_document_id_", p);
            str = h50.i("sound_path_", p);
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
                    gn4.h("Unsupported type");
                    return false;
                }
                str = "ReactionSoundPath";
                str2 = "ReactionSoundDocId";
            }
        }
        SharedPreferences notificationsSettings = getNotificationsSettings();
        long j2 = notificationsSettings.getLong(str2, 0L);
        String string = notificationsSettings.getString(str, "NoSound");
        tz7 tz7Var = new tz7();
        this.Q = tz7Var;
        if (j2 != 0) {
            tz7Var.e = new TLRPC.TL_document();
            this.Q.e.id = j2;
        } else {
            tz7Var.g = string;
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
        if (this.K == null || !this.L) {
            return;
        }
        SharedPreferences.Editor edit = getNotificationsSettings().edit();
        if (this.O != 0) {
            str = "sound_" + dz7.p(this.O, this.T, false);
            str2 = "sound_path_" + dz7.p(this.O, this.T, false);
            str3 = "sound_document_id_" + dz7.p(this.O, this.T, false);
            edit.putBoolean("sound_enabled_" + dz7.p(this.O, this.T, false), true);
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
                gn4.h("Unsupported type");
                return;
            } else {
                str = "ReactionSound";
                str2 = "ReactionSoundPath";
                str3 = "ReactionSoundDocId";
            }
        }
        tz7 tz7Var = this.K;
        if (tz7Var.a && (document = tz7Var.e) != null) {
            edit.putLong(str3, document.id);
            edit.putString(str, this.K.f);
            edit.putString(str2, "NoSound");
        } else if (tz7Var.g != null) {
            edit.putString(str, tz7Var.f);
            edit.putString(str2, this.K.g);
            edit.remove(str3);
        } else if (tz7Var.b) {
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
            getNotificationsController().c0(this.O, this.T, true);
        } else {
            getNotificationsController().b0(this.P);
            getNotificationCenter().k(ex7.h0, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        getNotificationCenter().n(this, ex7.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        getNotificationCenter().b(this, ex7.n5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ule uleVar = this.f;
        try {
            int u0 = yle.u0(yle.H6, uleVar);
            int u02 = yle.u0(yle.e7, uleVar);
            if (this.d != null) {
                if (u0 == this.U && u02 == this.V) {
                    return;
                }
                this.U = u0;
                this.V = u02;
                for (int i = 0; i < this.d.getChildCount(); i++) {
                    n0(this.d.getChildAt(i), u0, u02);
                }
                for (int i2 = 0; i2 < this.d.getCachedChildCount(); i2++) {
                    n0(this.d.S(i2), u0, u02);
                }
                for (int i3 = 0; i3 < this.d.getHiddenChildCount(); i3++) {
                    n0(this.d.Z(i3), u0, u02);
                }
                for (int i4 = 0; i4 < this.d.getAttachedScrapChildCount(); i4++) {
                    n0(this.d.R(i4), u0, u02);
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void p0() {
        SparseArray sparseArray = this.M;
        int size = sparseArray.size();
        gva gvaVar = this.simpleActionBar;
        if (size <= 0) {
            gvaVar.M();
        } else {
            gvaVar.a0(sparseArray.size(), this.simpleActionBar.N());
            this.simpleActionBar.h0();
        }
    }

    public final void q0() {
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

    @Override // s42
    public final void a0() {
    }

    @Override // s42
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
