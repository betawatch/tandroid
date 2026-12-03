// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class va2 extends e implements tr5, as7 {
    public TLRPC.TL_chatBannedRights A0;
    public TLRPC.TL_chatBannedRights B0;
    public final long C0;
    public TLRPC.User D0;
    public LinearLayout E;
    public TLRPC.UserFull E0;
    public EditTextBoldCursor F;
    public boolean F0;
    public LinearLayout G;
    public boolean G0;
    public fia H;
    public boolean H0;
    public qqb I;
    public boolean I0;
    public qqb J;
    public boolean J0;
    public qqb K;
    public boolean K0;
    public qqb L;
    public TLRPC.ChatReactions L0;
    public k88 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public qqb N;
    public boolean N0;
    public qqb O;
    public boolean O0;
    public qqb P;
    public boolean P0;
    public grb Q;
    public final ArrayList Q0;
    public qqb R;
    public final sa2 R0;
    public LinearLayout S;
    public l79 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public qqb U;
    public qqb V;
    public qqb W;
    public qqb X;
    public qqb Y;
    public qqb Z;
    public era a;
    public qqb a0;
    public qd b;
    public qqb b0;
    public UndoView c;
    public ta2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public kc0 e;
    public osb e0;
    public z81 f;
    public qqb f0;
    public qqb g0;
    public AnimatorSet h;
    public qp2 h0;
    public grb i0;
    public qqb j0;
    public grb k0;
    public qqb l0;
    public qqb m0;
    public RadialProgressView n;
    public qqb n0;
    public qqb o0;
    public qqb p0;
    public qqb q0;
    public final pc0 r;
    public qqb r0;
    public final ur5 s;
    public grb s0;
    public grb t0;
    public qqb u0;
    public TLRPC.FileLocation v0;
    public ow3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public y3a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public va2(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new sa2(this);
        this.r = new pc0((stb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new ur5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new ur5((M0 == null || !oe2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        fi4 fi4Var = new fi4(10);
        fi4Var.a.setTypeface(pl.p1("fonts/num.otf"));
        fi4Var.f = wtb.w0(null, wtb.Ck, false);
        fi4Var.n = false;
        spannableStringBuilder.setSpan(fi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String e0(TLRPC.User user) {
        String str = user.username;
        if (str != null) {
            return str;
        }
        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_username tL_username = arrayList.get(i);
            i++;
            TLRPC.TL_username tL_username2 = tL_username;
            if (tL_username2.active) {
                return tL_username2.username;
            }
        }
        return null;
    }

    @Override // tr5
    public final void J(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // tr5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // tr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new aj1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.yj));
        hashSet.add(Integer.valueOf(wtb.xj));
        hashSet.add(Integer.valueOf(wtb.wj));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
    }

    public final boolean c0(boolean z) {
        ow3 ow3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        byte b = 1;
        byte b2 = 0;
        String str3 = "";
        if (this.C0 != 0) {
            TLRPC.UserFull userFull = this.E0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            ow3 ow3Var2 = this.w;
            if ((ow3Var2 != null && !this.D0.first_name.equals(ow3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = qf6.M0(2131743364, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = qf6.M0(2131752956, null);
                    alertDialog$Builder.j(qf6.M0(2131754201, null), new pa2(this, b2));
                    alertDialog$Builder.g(qf6.M0(2131747294, null), new pa2(this, b));
                    showDialog(qdVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && (str = chatFull.about) != null) {
            str3 = str;
        }
        if ((chatFull != null && oe2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((ow3Var = this.w) != null && !this.x0.title.equals(ow3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = qf6.M0(2131743364, "UserRestrictionsApplyChanges");
                qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = M02;
                if (this.J0) {
                    qdVar2.U = qf6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    qdVar2.U = qf6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(qf6.M0(2131754201, "ApplyTheme"), new pa2(this, (byte) 2));
                alertDialog$Builder2.g(qf6.M0(2131747294, "PassportDiscard"), new pa2(this, (byte) 3));
                showDialog(qdVar2);
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x090d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x094c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x096e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x09cf  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x09dc  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x09e9  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x1038  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x1045  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x10a7  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x10d3  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x10db  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x10ac  */
    /* JADX WARN: Type inference failed for: r22v21 */
    /* JADX WARN: Type inference failed for: r22v23 */
    /* JADX WARN: Type inference failed for: r22v24 */
    /* JADX WARN: Type inference failed for: r22v4, types: [boolean] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ?? r22;
        int i;
        Context context2;
        CharSequence charSequence;
        Integer num;
        hz0 hz0Var;
        int i2;
        final va2 va2Var;
        int i3;
        qub qubVar;
        int i4;
        Integer num2;
        boolean z;
        CharSequence b1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.Chat chat;
        final byte b;
        TLRPC.User user;
        final va2 va2Var2;
        Context context3;
        TLRPC.Chat chat2;
        TLRPC.ChatFull chatFull;
        long j;
        long j2;
        boolean z2;
        String format;
        int i5;
        qqb qqbVar;
        qqb qqbVar2;
        int i6;
        qqb qqbVar3;
        qqb qqbVar4;
        qqb qqbVar5;
        qqb qqbVar6;
        TLRPC.ChatFull chatFull2;
        int i7;
        int i8;
        float f;
        Context context4;
        float f2;
        final va2 va2Var3;
        TLRPC.ChatFull chatFull3;
        TLRPC.ChatFull chatFull4;
        final byte b2 = 1;
        setHasOwnBackground(true);
        ow3 ow3Var = this.w;
        if (ow3Var != null) {
            ow3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 24));
        hz0 hz0Var2 = new hz0(this, context, (byte) 2);
        hz0Var2.setOnTouchListener(new e12((byte) 3));
        this.fragmentView = hz0Var2;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        y3a y3aVar = new y3a(context, this.x, this.resourceProvider, false);
        this.y = y3aVar;
        y3aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        hz0Var2.addView(this.y, sye.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(qf6.L0(2131752379));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i9 = wtb.d6;
        uub.h(i9, null, linearLayout2);
        u1Var.addView(this.d, sye.o(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d.addView(frameLayout, sye.o(-1, -2));
        kc0 kc0Var = new kc0((byte) 3, context, this);
        this.e = kc0Var;
        kc0Var.setRoundRadius(this.F0 ? pl.M(16.0f) : pl.M(32.0f));
        byte b3 = 4;
        if (this.D0 != null || oe2.d(this.x0)) {
            kc0 kc0Var2 = this.e;
            boolean z3 = qf6.a0;
            frameLayout.addView(kc0Var2, sye.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            z81 z81Var = new z81(this, context, paint, b3);
            this.f = z81Var;
            boolean z4 = qf6.a0;
            frameLayout.addView(z81Var, sye.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(pl.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z5 = qf6.a0;
            frameLayout.addView(radialProgressView2, sye.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            s0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b2;
                    byte b5 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b4) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j3 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j3 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j3));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = va2Var4.w0;
                            qqb qqbVar7 = va2Var4.I;
                            boolean z6 = qqbVar7 != null && qqbVar7.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j4;
                            kb2Var.o0 = z6;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b5);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
        } else {
            kc0 kc0Var3 = this.e;
            boolean z6 = qf6.a0;
            frameLayout.addView(kc0Var3, sye.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 12.0f));
        }
        ow3 ow3Var2 = new ow3(context, hz0Var2, this);
        this.w = ow3Var2;
        long j3 = this.C0;
        if (j3 != 0) {
            r22 = 0;
            ow3Var2.setHint(qf6.L0(2131752997));
        } else if (this.J0) {
            ow3Var2.setHint(qf6.M0(2131751081, "EnterChannelName"));
            r22 = false;
        } else {
            ow3Var2.setHint(qf6.M0(2131749168, "GroupName"));
            r22 = false;
        }
        ow3 ow3Var3 = this.w;
        TLRPC.Chat chat3 = this.x0;
        ow3Var3.setEnabled((chat3 != null || oe2.d(chat3)) ? true : r22);
        ow3 ow3Var4 = this.w;
        ow3Var4.setFocusable(ow3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new b7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        ow3 ow3Var5 = this.w;
        boolean z7 = qf6.a0;
        frameLayout.addView(ow3Var5, sye.d(-1, -2.0f, 16, z7 ? 5.0f : 96.0f, 0.0f, z7 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, sye.o(-1, -2));
        final byte b4 = 12;
        if (this.D0 != null || oe2.d(this.x0)) {
            ta2 ta2Var = new ta2(context);
            this.c0 = ta2Var;
            uub.Q(ta2Var, wtb.L0(r22), null, uub.M(wtb.i6));
            this.c0.g(wtb.v6, wtb.u6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    byte b5 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = va2Var4.w0;
                            qqb qqbVar7 = va2Var4.I;
                            boolean z62 = qqbVar7 != null && qqbVar7.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j4;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b5);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, sye.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        uub.E(this.F, wtb.H6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i10 = wtb.G6;
        uub.X(editTextBoldCursor2, i10, null);
        int i11 = r22;
        this.F.setPadding(i11, i11, i11, pl.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(qf6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || oe2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(es7.d4)});
        this.F.setHint(qf6.M0(2131751417, "DescriptionOptionalPlaceholder"));
        uub.u(this.F, i10);
        this.F.setCursorSize(pl.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, sye.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, sye.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new j(this, (byte) 7));
        this.F.addTextChangedListener(new hj1((byte) 1));
        fia fiaVar = new fia(context);
        this.H = fiaVar;
        u1Var.addView(fiaVar, sye.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, sye.o(-1, -2));
        TLRPC.Chat chat4 = this.x0;
        if (chat4 != null) {
            if (chat4.megagroup && ((chatFull4 = this.y0) == null || chatFull4.can_set_location)) {
                qqb qqbVar7 = new qqb(context);
                this.I = qqbVar7;
                uub.Q(qqbVar7, wtb.L0(true), uub.M(i9), uub.M(wtb.i6));
                this.G.addView(this.I, sye.o(-1, -2));
                final byte b5 = 15;
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: ja2
                    public final /* synthetic */ va2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b5;
                        byte b52 = 4;
                        er5 er5Var = null;
                        va2 va2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", va2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                sh2 sh2Var = new sh2(bundle);
                                sh2Var.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var);
                                break;
                            case 1:
                                sa2 sa2Var = va2Var4.R0;
                                long j32 = va2Var4.C0;
                                if (!va2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, va2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, va2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", va2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                sh2 sh2Var2 = new sh2(bundle2);
                                sh2Var2.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var2);
                                break;
                            case 3:
                                va2Var4.presentFragment(new pv0(va2Var4.w0));
                                break;
                            case 4:
                                va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                break;
                            case 5:
                                va2Var4.presentFragment(new yg1(va2Var4.x0));
                                break;
                            case 6:
                                va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", va2Var4.C0);
                                va2Var4.presentFragment(new xf1(bundle3));
                                break;
                            case 8:
                                va2Var4.presentFragment(new cc(va2Var4.C0));
                                break;
                            case 9:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                break;
                            case 10:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                break;
                            case 11:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                break;
                            case 12:
                                va2Var4.n0();
                                break;
                            case 13:
                                va2Var4.i0();
                                break;
                            case 14:
                                va2 va2Var5 = this.b;
                                rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                break;
                            case 15:
                                if (pl.J1(va2Var4)) {
                                    wg6 wg6Var = new wg6(4);
                                    wg6Var.m0 = -va2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                    va2Var4.presentFragment(wg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = va2Var4.w0;
                                qqb qqbVar72 = va2Var4.I;
                                boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                kb2 kb2Var = new kb2(null);
                                kb2Var.N = new ArrayList();
                                kb2Var.O = new ArrayList();
                                kb2Var.Q = new ArrayList();
                                kb2Var.d0 = true;
                                kb2Var.g0 = new ArrayList();
                                kb2Var.p0 = new HashMap();
                                kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                kb2Var.t0 = false;
                                kb2Var.a0 = j4;
                                kb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                kb2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        kb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        kb2Var.d0(false);
                                    }
                                }
                                va2Var4.presentFragment(kb2Var);
                                break;
                            case 17:
                                long j5 = va2Var4.w0;
                                dc2 dc2Var = new dc2(null);
                                dc2Var.w = new ArrayList();
                                dc2Var.P = false;
                                dc2Var.Q = false;
                                dc2Var.F = j5;
                                TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                dc2Var.f = M02;
                                dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                dc2Var.h = va2Var4.y0;
                                va2Var4.presentFragment(dc2Var);
                                break;
                            case 18:
                                oo8 oo8Var = new oo8(va2Var4.w0);
                                oo8Var.s = new pa2(va2Var4, b52);
                                va2Var4.presentFragment(oo8Var);
                                break;
                            case 19:
                                va2Var4.f0();
                                break;
                            case 20:
                                zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                zf5Var.c = va2Var4.M0;
                                zf5Var.m0 = va2Var4;
                                va2Var4.presentFragment(zf5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", va2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                sh2 sh2Var3 = new sh2(bundle4);
                                sh2Var3.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var3);
                                break;
                            case 22:
                                do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                do6Var.m0(chatFull8, chatFull8.exported_invite);
                                va2Var4.presentFragment(do6Var);
                                break;
                            case 23:
                                if (!oe2.V(va2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", va2Var4.w0);
                                    ve2 ve2Var = new ve2(bundle5);
                                    TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                    ve2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (ve2Var.a == null) {
                                            ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                        }
                                        ve2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ve2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ve2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ve2Var.w = (byte) 1;
                                        }
                                    }
                                    va2Var4.presentFragment(ve2Var);
                                    break;
                                } else {
                                    va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = x07.j(9, "chatMode");
                                j6.putLong("chat_id", va2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                va2Var4.presentFragment(new cw1(j6));
                                break;
                        }
                    }
                });
            }
            if (this.x0.creator && ((chatFull3 = this.y0) == null || chatFull3.can_set_username)) {
                qqb qqbVar8 = new qqb(context);
                this.J = qqbVar8;
                uub.Q(qqbVar8, wtb.L0(true), uub.M(i9), uub.M(wtb.i6));
                this.G.addView(this.J, sye.o(-1, -2));
                final byte b6 = 16;
                this.J.setOnClickListener(new View.OnClickListener(this) { // from class: ja2
                    public final /* synthetic */ va2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b6;
                        byte b52 = 4;
                        er5 er5Var = null;
                        va2 va2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", va2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                sh2 sh2Var = new sh2(bundle);
                                sh2Var.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var);
                                break;
                            case 1:
                                sa2 sa2Var = va2Var4.R0;
                                long j32 = va2Var4.C0;
                                if (!va2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, va2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, va2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", va2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                sh2 sh2Var2 = new sh2(bundle2);
                                sh2Var2.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var2);
                                break;
                            case 3:
                                va2Var4.presentFragment(new pv0(va2Var4.w0));
                                break;
                            case 4:
                                va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                break;
                            case 5:
                                va2Var4.presentFragment(new yg1(va2Var4.x0));
                                break;
                            case 6:
                                va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", va2Var4.C0);
                                va2Var4.presentFragment(new xf1(bundle3));
                                break;
                            case 8:
                                va2Var4.presentFragment(new cc(va2Var4.C0));
                                break;
                            case 9:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                break;
                            case 10:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                break;
                            case 11:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                break;
                            case 12:
                                va2Var4.n0();
                                break;
                            case 13:
                                va2Var4.i0();
                                break;
                            case 14:
                                va2 va2Var5 = this.b;
                                rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                break;
                            case 15:
                                if (pl.J1(va2Var4)) {
                                    wg6 wg6Var = new wg6(4);
                                    wg6Var.m0 = -va2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                    va2Var4.presentFragment(wg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = va2Var4.w0;
                                qqb qqbVar72 = va2Var4.I;
                                boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                kb2 kb2Var = new kb2(null);
                                kb2Var.N = new ArrayList();
                                kb2Var.O = new ArrayList();
                                kb2Var.Q = new ArrayList();
                                kb2Var.d0 = true;
                                kb2Var.g0 = new ArrayList();
                                kb2Var.p0 = new HashMap();
                                kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                kb2Var.t0 = false;
                                kb2Var.a0 = j4;
                                kb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                kb2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        kb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        kb2Var.d0(false);
                                    }
                                }
                                va2Var4.presentFragment(kb2Var);
                                break;
                            case 17:
                                long j5 = va2Var4.w0;
                                dc2 dc2Var = new dc2(null);
                                dc2Var.w = new ArrayList();
                                dc2Var.P = false;
                                dc2Var.Q = false;
                                dc2Var.F = j5;
                                TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                dc2Var.f = M02;
                                dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                dc2Var.h = va2Var4.y0;
                                va2Var4.presentFragment(dc2Var);
                                break;
                            case 18:
                                oo8 oo8Var = new oo8(va2Var4.w0);
                                oo8Var.s = new pa2(va2Var4, b52);
                                va2Var4.presentFragment(oo8Var);
                                break;
                            case 19:
                                va2Var4.f0();
                                break;
                            case 20:
                                zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                zf5Var.c = va2Var4.M0;
                                zf5Var.m0 = va2Var4;
                                va2Var4.presentFragment(zf5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", va2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                sh2 sh2Var3 = new sh2(bundle4);
                                sh2Var3.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var3);
                                break;
                            case 22:
                                do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                do6Var.m0(chatFull8, chatFull8.exported_invite);
                                va2Var4.presentFragment(do6Var);
                                break;
                            case 23:
                                if (!oe2.V(va2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", va2Var4.w0);
                                    ve2 ve2Var = new ve2(bundle5);
                                    TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                    ve2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (ve2Var.a == null) {
                                            ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                        }
                                        ve2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ve2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ve2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ve2Var.w = (byte) 1;
                                        }
                                    }
                                    va2Var4.presentFragment(ve2Var);
                                    break;
                                } else {
                                    va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = x07.j(9, "chatMode");
                                j6.putLong("chat_id", va2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                va2Var4.presentFragment(new cw1(j6));
                                break;
                        }
                    }
                });
            }
            if (oe2.T(this.x0) && ((this.J0 && oe2.y(1, this.x0)) || (!this.J0 && oe2.y(0, this.x0)))) {
                qqb qqbVar9 = new qqb(context);
                this.K = qqbVar9;
                uub.Q(qqbVar9, wtb.L0(true), uub.M(i9), uub.M(wtb.i6));
                this.G.addView(this.K, sye.o(-1, -2));
                final byte b7 = 17;
                this.K.setOnClickListener(new View.OnClickListener(this) { // from class: ja2
                    public final /* synthetic */ va2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b7;
                        byte b52 = 4;
                        er5 er5Var = null;
                        va2 va2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", va2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                sh2 sh2Var = new sh2(bundle);
                                sh2Var.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var);
                                break;
                            case 1:
                                sa2 sa2Var = va2Var4.R0;
                                long j32 = va2Var4.C0;
                                if (!va2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, va2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, va2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", va2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                sh2 sh2Var2 = new sh2(bundle2);
                                sh2Var2.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var2);
                                break;
                            case 3:
                                va2Var4.presentFragment(new pv0(va2Var4.w0));
                                break;
                            case 4:
                                va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                break;
                            case 5:
                                va2Var4.presentFragment(new yg1(va2Var4.x0));
                                break;
                            case 6:
                                va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", va2Var4.C0);
                                va2Var4.presentFragment(new xf1(bundle3));
                                break;
                            case 8:
                                va2Var4.presentFragment(new cc(va2Var4.C0));
                                break;
                            case 9:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                break;
                            case 10:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                break;
                            case 11:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                break;
                            case 12:
                                va2Var4.n0();
                                break;
                            case 13:
                                va2Var4.i0();
                                break;
                            case 14:
                                va2 va2Var5 = this.b;
                                rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                break;
                            case 15:
                                if (pl.J1(va2Var4)) {
                                    wg6 wg6Var = new wg6(4);
                                    wg6Var.m0 = -va2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                    va2Var4.presentFragment(wg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = va2Var4.w0;
                                qqb qqbVar72 = va2Var4.I;
                                boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                kb2 kb2Var = new kb2(null);
                                kb2Var.N = new ArrayList();
                                kb2Var.O = new ArrayList();
                                kb2Var.Q = new ArrayList();
                                kb2Var.d0 = true;
                                kb2Var.g0 = new ArrayList();
                                kb2Var.p0 = new HashMap();
                                kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                kb2Var.t0 = false;
                                kb2Var.a0 = j4;
                                kb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                kb2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        kb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        kb2Var.d0(false);
                                    }
                                }
                                va2Var4.presentFragment(kb2Var);
                                break;
                            case 17:
                                long j5 = va2Var4.w0;
                                dc2 dc2Var = new dc2(null);
                                dc2Var.w = new ArrayList();
                                dc2Var.P = false;
                                dc2Var.Q = false;
                                dc2Var.F = j5;
                                TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                dc2Var.f = M02;
                                dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                dc2Var.h = va2Var4.y0;
                                va2Var4.presentFragment(dc2Var);
                                break;
                            case 18:
                                oo8 oo8Var = new oo8(va2Var4.w0);
                                oo8Var.s = new pa2(va2Var4, b52);
                                va2Var4.presentFragment(oo8Var);
                                break;
                            case 19:
                                va2Var4.f0();
                                break;
                            case 20:
                                zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                zf5Var.c = va2Var4.M0;
                                zf5Var.m0 = va2Var4;
                                va2Var4.presentFragment(zf5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", va2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                sh2 sh2Var3 = new sh2(bundle4);
                                sh2Var3.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var3);
                                break;
                            case 22:
                                do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                do6Var.m0(chatFull8, chatFull8.exported_invite);
                                va2Var4.presentFragment(do6Var);
                                break;
                            case 23:
                                if (!oe2.V(va2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", va2Var4.w0);
                                    ve2 ve2Var = new ve2(bundle5);
                                    TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                    ve2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (ve2Var.a == null) {
                                            ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                        }
                                        ve2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ve2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ve2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ve2Var.w = (byte) 1;
                                        }
                                    }
                                    va2Var4.presentFragment(ve2Var);
                                    break;
                                } else {
                                    va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = x07.j(9, "chatMode");
                                j6.putLong("chat_id", va2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                va2Var4.presentFragment(new cw1(j6));
                                break;
                        }
                    }
                });
            }
            if (oe2.V(this.x0) && this.J0 && oe2.y(1, this.x0)) {
                qqb qqbVar10 = new qqb(context);
                this.L = qqbVar10;
                uub.Q(qqbVar10, wtb.L0(true), uub.M(i9), uub.M(wtb.i6));
                this.L.s(qf6.L0(2131746810), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.G.addView(this.L, sye.o(-1, -2));
                final byte b8 = 18;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: ja2
                    public final /* synthetic */ va2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b8;
                        byte b52 = 4;
                        er5 er5Var = null;
                        va2 va2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", va2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                sh2 sh2Var = new sh2(bundle);
                                sh2Var.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var);
                                break;
                            case 1:
                                sa2 sa2Var = va2Var4.R0;
                                long j32 = va2Var4.C0;
                                if (!va2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, va2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, va2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", va2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                sh2 sh2Var2 = new sh2(bundle2);
                                sh2Var2.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var2);
                                break;
                            case 3:
                                va2Var4.presentFragment(new pv0(va2Var4.w0));
                                break;
                            case 4:
                                va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                break;
                            case 5:
                                va2Var4.presentFragment(new yg1(va2Var4.x0));
                                break;
                            case 6:
                                va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", va2Var4.C0);
                                va2Var4.presentFragment(new xf1(bundle3));
                                break;
                            case 8:
                                va2Var4.presentFragment(new cc(va2Var4.C0));
                                break;
                            case 9:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                break;
                            case 10:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                break;
                            case 11:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                break;
                            case 12:
                                va2Var4.n0();
                                break;
                            case 13:
                                va2Var4.i0();
                                break;
                            case 14:
                                va2 va2Var5 = this.b;
                                rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                break;
                            case 15:
                                if (pl.J1(va2Var4)) {
                                    wg6 wg6Var = new wg6(4);
                                    wg6Var.m0 = -va2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                    va2Var4.presentFragment(wg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = va2Var4.w0;
                                qqb qqbVar72 = va2Var4.I;
                                boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                kb2 kb2Var = new kb2(null);
                                kb2Var.N = new ArrayList();
                                kb2Var.O = new ArrayList();
                                kb2Var.Q = new ArrayList();
                                kb2Var.d0 = true;
                                kb2Var.g0 = new ArrayList();
                                kb2Var.p0 = new HashMap();
                                kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                kb2Var.t0 = false;
                                kb2Var.a0 = j4;
                                kb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                kb2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        kb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        kb2Var.d0(false);
                                    }
                                }
                                va2Var4.presentFragment(kb2Var);
                                break;
                            case 17:
                                long j5 = va2Var4.w0;
                                dc2 dc2Var = new dc2(null);
                                dc2Var.w = new ArrayList();
                                dc2Var.P = false;
                                dc2Var.Q = false;
                                dc2Var.F = j5;
                                TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                dc2Var.f = M02;
                                dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                dc2Var.h = va2Var4.y0;
                                va2Var4.presentFragment(dc2Var);
                                break;
                            case 18:
                                oo8 oo8Var = new oo8(va2Var4.w0);
                                oo8Var.s = new pa2(va2Var4, b52);
                                va2Var4.presentFragment(oo8Var);
                                break;
                            case 19:
                                va2Var4.f0();
                                break;
                            case 20:
                                zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                zf5Var.c = va2Var4.M0;
                                zf5Var.m0 = va2Var4;
                                va2Var4.presentFragment(zf5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", va2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                sh2 sh2Var3 = new sh2(bundle4);
                                sh2Var3.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var3);
                                break;
                            case 22:
                                do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                do6Var.m0(chatFull8, chatFull8.exported_invite);
                                va2Var4.presentFragment(do6Var);
                                break;
                            case 23:
                                if (!oe2.V(va2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", va2Var4.w0);
                                    ve2 ve2Var = new ve2(bundle5);
                                    TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                    ve2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (ve2Var.a == null) {
                                            ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                        }
                                        ve2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ve2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ve2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ve2Var.w = (byte) 1;
                                        }
                                    }
                                    va2Var4.presentFragment(ve2Var);
                                    break;
                                } else {
                                    va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = x07.j(9, "chatMode");
                                j6.putLong("chat_id", va2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                va2Var4.presentFragment(new cw1(j6));
                                break;
                        }
                    }
                });
            } else {
                i7 = -1;
            }
            if (oe2.V(this.x0) && oe2.d(this.x0)) {
                i = i9;
                charSequence = "";
                hz0Var = hz0Var2;
                i8 = 12;
                i3 = -1;
                f = -2.0f;
                k88 k88Var = new k88(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                this.M = k88Var;
                uub.Q(k88Var, wtb.L0(true), uub.M(i), uub.M(wtb.i6));
                this.G.addView(this.M, sye.o(-1, -2));
                final byte b9 = 19;
                this.M.setOnClickListener(new View.OnClickListener(this) { // from class: ja2
                    public final /* synthetic */ va2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b9;
                        byte b52 = 4;
                        er5 er5Var = null;
                        va2 va2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", va2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                sh2 sh2Var = new sh2(bundle);
                                sh2Var.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var);
                                break;
                            case 1:
                                sa2 sa2Var = va2Var4.R0;
                                long j32 = va2Var4.C0;
                                if (!va2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, va2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, va2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", va2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                sh2 sh2Var2 = new sh2(bundle2);
                                sh2Var2.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var2);
                                break;
                            case 3:
                                va2Var4.presentFragment(new pv0(va2Var4.w0));
                                break;
                            case 4:
                                va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                break;
                            case 5:
                                va2Var4.presentFragment(new yg1(va2Var4.x0));
                                break;
                            case 6:
                                va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", va2Var4.C0);
                                va2Var4.presentFragment(new xf1(bundle3));
                                break;
                            case 8:
                                va2Var4.presentFragment(new cc(va2Var4.C0));
                                break;
                            case 9:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                break;
                            case 10:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                break;
                            case 11:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                break;
                            case 12:
                                va2Var4.n0();
                                break;
                            case 13:
                                va2Var4.i0();
                                break;
                            case 14:
                                va2 va2Var5 = this.b;
                                rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                break;
                            case 15:
                                if (pl.J1(va2Var4)) {
                                    wg6 wg6Var = new wg6(4);
                                    wg6Var.m0 = -va2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                    va2Var4.presentFragment(wg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = va2Var4.w0;
                                qqb qqbVar72 = va2Var4.I;
                                boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                kb2 kb2Var = new kb2(null);
                                kb2Var.N = new ArrayList();
                                kb2Var.O = new ArrayList();
                                kb2Var.Q = new ArrayList();
                                kb2Var.d0 = true;
                                kb2Var.g0 = new ArrayList();
                                kb2Var.p0 = new HashMap();
                                kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                kb2Var.t0 = false;
                                kb2Var.a0 = j4;
                                kb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                kb2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        kb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        kb2Var.d0(false);
                                    }
                                }
                                va2Var4.presentFragment(kb2Var);
                                break;
                            case 17:
                                long j5 = va2Var4.w0;
                                dc2 dc2Var = new dc2(null);
                                dc2Var.w = new ArrayList();
                                dc2Var.P = false;
                                dc2Var.Q = false;
                                dc2Var.F = j5;
                                TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                dc2Var.f = M02;
                                dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                dc2Var.h = va2Var4.y0;
                                va2Var4.presentFragment(dc2Var);
                                break;
                            case 18:
                                oo8 oo8Var = new oo8(va2Var4.w0);
                                oo8Var.s = new pa2(va2Var4, b52);
                                va2Var4.presentFragment(oo8Var);
                                break;
                            case 19:
                                va2Var4.f0();
                                break;
                            case 20:
                                zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                zf5Var.c = va2Var4.M0;
                                zf5Var.m0 = va2Var4;
                                va2Var4.presentFragment(zf5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", va2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                sh2 sh2Var3 = new sh2(bundle4);
                                sh2Var3.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var3);
                                break;
                            case 22:
                                do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                do6Var.m0(chatFull8, chatFull8.exported_invite);
                                va2Var4.presentFragment(do6Var);
                                break;
                            case 23:
                                if (!oe2.V(va2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", va2Var4.w0);
                                    ve2 ve2Var = new ve2(bundle5);
                                    TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                    ve2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (ve2Var.a == null) {
                                            ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                        }
                                        ve2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ve2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ve2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ve2Var.w = (byte) 1;
                                        }
                                    }
                                    va2Var4.presentFragment(ve2Var);
                                    break;
                                } else {
                                    va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = x07.j(9, "chatMode");
                                j6.putLong("chat_id", va2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                va2Var4.presentFragment(new cw1(j6));
                                break;
                        }
                    }
                });
            } else {
                i = i9;
                charSequence = "";
                hz0Var = hz0Var2;
                i8 = 12;
                f = -2.0f;
                i3 = i7;
            }
            if (!oe2.V(this.x0) || oe2.Y(this.x0)) {
                context4 = context;
                num = 1;
                f2 = f;
                i2 = i8;
                va2Var3 = this;
            } else {
                long j4 = -this.x0.id;
                num = 1;
                qqb qqbVar11 = new qqb(23, this.resourceProvider, context, false, true);
                context4 = context;
                this.N = qqbVar11;
                uub.Q(qqbVar11, wtb.L0(true), uub.M(i), uub.M(wtb.i6));
                this.N.n(R.drawable.msg_translate, qf6.L0(2131752424), this.x0.autotranslation);
                final byte b10 = 0;
                getMessagesController().G0().a(j4, new qic(this) { // from class: na2
                    public final /* synthetic */ va2 b;

                    {
                        this.b = this;
                    }

                    @Override // qic
                    public final void a(Object obj) {
                        byte b11 = b10;
                        va2 va2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b11) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    va2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < va2Var4.getMessagesController().n4.e2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                va2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.G.addView(this.N, sye.o(i3, -2));
                i2 = i8;
                f2 = f;
                va2Var3 = this;
                this.N.setOnClickListener(new lg(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!va2Var3.J0 && oe2.w(2, va2Var3.x0) && (oe2.T(va2Var3.x0) || va2Var3.x0.creator)) {
                qqb qqbVar12 = new qqb(context4);
                va2Var3.O = qqbVar12;
                uub.Q(qqbVar12, wtb.L0(true), uub.M(i), uub.M(wtb.i6));
                va2Var3.G.addView(va2Var3.O, sye.o(i3, -2));
                va2Var3.O.setOnClickListener(new sc1((Object) va2Var3, (Object) context4, (byte) 15));
            }
            if (oe2.n0(va2Var3.x0) && oe2.N(va2Var3.x0) && !oe2.Y(va2Var3.x0)) {
                final byte b11 = 1;
                ah7.s1(va2Var3.currentAccount).G0().a(-va2Var3.x0.id, new qic(va2Var3) { // from class: na2
                    public final /* synthetic */ va2 b;

                    {
                        this.b = va2Var3;
                    }

                    @Override // qic
                    public final void a(Object obj) {
                        byte b112 = b11;
                        va2 va2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b112) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    va2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < va2Var4.getMessagesController().n4.e2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                va2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                Context context5 = context4;
                va2Var = this;
                k88 k88Var2 = new k88(va2Var3.currentAccount, -va2Var3.x0.id, getResourceProvider(), context5);
                va2Var.M = k88Var2;
                uub.Q(k88Var2, wtb.L0(true), uub.M(i), uub.M(wtb.i6));
                va2Var.G.addView(va2Var.M, sye.o(i3, -2));
                final byte b12 = 20;
                va2Var.M.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                    public final /* synthetic */ va2 b;

                    {
                        this.b = va2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b12;
                        byte b52 = 4;
                        er5 er5Var = null;
                        va2 va2Var4 = this.b;
                        switch (b42) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", va2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                sh2 sh2Var = new sh2(bundle);
                                sh2Var.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var);
                                break;
                            case 1:
                                sa2 sa2Var = va2Var4.R0;
                                long j32 = va2Var4.C0;
                                if (!va2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, va2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.Photo photo = chatFull5.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, va2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i112 = userProfilePhoto2.dc_id;
                                            if (i112 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i112;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", va2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                sh2 sh2Var2 = new sh2(bundle2);
                                sh2Var2.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var2);
                                break;
                            case 3:
                                va2Var4.presentFragment(new pv0(va2Var4.w0));
                                break;
                            case 4:
                                va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                break;
                            case 5:
                                va2Var4.presentFragment(new yg1(va2Var4.x0));
                                break;
                            case 6:
                                va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", va2Var4.C0);
                                va2Var4.presentFragment(new xf1(bundle3));
                                break;
                            case 8:
                                va2Var4.presentFragment(new cc(va2Var4.C0));
                                break;
                            case 9:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                break;
                            case 10:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                break;
                            case 11:
                                l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                break;
                            case 12:
                                va2Var4.n0();
                                break;
                            case 13:
                                va2Var4.i0();
                                break;
                            case 14:
                                va2 va2Var5 = this.b;
                                rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                break;
                            case 15:
                                if (pl.J1(va2Var4)) {
                                    wg6 wg6Var = new wg6(4);
                                    wg6Var.m0 = -va2Var4.w0;
                                    TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                    if (chatFull6 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                    va2Var4.presentFragment(wg6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j42 = va2Var4.w0;
                                qqb qqbVar72 = va2Var4.I;
                                boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                kb2 kb2Var = new kb2(null);
                                kb2Var.N = new ArrayList();
                                kb2Var.O = new ArrayList();
                                kb2Var.Q = new ArrayList();
                                kb2Var.d0 = true;
                                kb2Var.g0 = new ArrayList();
                                kb2Var.p0 = new HashMap();
                                kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                kb2Var.t0 = false;
                                kb2Var.a0 = j42;
                                kb2Var.o0 = z62;
                                TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                kb2Var.Z = chatFull7;
                                if (chatFull7 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        kb2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        kb2Var.d0(false);
                                    }
                                }
                                va2Var4.presentFragment(kb2Var);
                                break;
                            case 17:
                                long j5 = va2Var4.w0;
                                dc2 dc2Var = new dc2(null);
                                dc2Var.w = new ArrayList();
                                dc2Var.P = false;
                                dc2Var.Q = false;
                                dc2Var.F = j5;
                                TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                dc2Var.f = M02;
                                dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                dc2Var.h = va2Var4.y0;
                                va2Var4.presentFragment(dc2Var);
                                break;
                            case 18:
                                oo8 oo8Var = new oo8(va2Var4.w0);
                                oo8Var.s = new pa2(va2Var4, b52);
                                va2Var4.presentFragment(oo8Var);
                                break;
                            case 19:
                                va2Var4.f0();
                                break;
                            case 20:
                                zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                zf5Var.c = va2Var4.M0;
                                zf5Var.m0 = va2Var4;
                                va2Var4.presentFragment(zf5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", va2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                sh2 sh2Var3 = new sh2(bundle4);
                                sh2Var3.B0(va2Var4.y0);
                                va2Var4.presentFragment(sh2Var3);
                                break;
                            case 22:
                                do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                do6Var.m0(chatFull8, chatFull8.exported_invite);
                                va2Var4.presentFragment(do6Var);
                                break;
                            case 23:
                                if (!oe2.V(va2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", va2Var4.w0);
                                    ve2 ve2Var = new ve2(bundle5);
                                    TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                    ve2Var.b = chatFull9;
                                    if (chatFull9 != null) {
                                        if (ve2Var.a == null) {
                                            ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                        }
                                        ve2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ve2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ve2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ve2Var.w = (byte) 1;
                                        }
                                    }
                                    va2Var4.presentFragment(ve2Var);
                                    break;
                                } else {
                                    va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = x07.j(9, "chatMode");
                                j6.putLong("chat_id", va2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                va2Var4.presentFragment(new cw1(j6));
                                break;
                        }
                    }
                });
            } else {
                va2Var = va2Var3;
            }
            if (va2Var.J0 || !va2Var.x0.creator) {
                context2 = context;
            } else {
                qqb qqbVar13 = new qqb(23, null, context, false, true);
                context2 = context;
                va2Var.R = qqbVar13;
                uub.Q(qqbVar13, wtb.L0(true), uub.M(i), uub.M(wtb.i6));
                va2Var.R.n(R.drawable.msg_topics, qf6.L0(2131752239), va2Var.F0);
                va2Var.R.getCheckBox().setIcon(va2Var.G0 ? 0 : R.drawable.permission_locked);
                va2Var.G.addView(va2Var.R, sye.c(f2, i3));
                va2Var.R.setOnClickListener(new sc1((Object) va2Var, (Object) frameLayout, (byte) 16));
            }
            va2Var.t0();
        } else {
            i = i9;
            context2 = context;
            charSequence = "";
            num = 1;
            hz0Var = hz0Var2;
            i2 = 12;
            va2Var = this;
            i3 = -1;
        }
        va2Var.simpleActionBar.C();
        if (va2Var.D0 == null && !oe2.d(va2Var.x0) && va2Var.O == null) {
            qubVar = null;
        } else {
            qubVar = null;
            va2Var.a = va2Var.simpleActionBar.B(1, qf6.L0(2131745658), null, null);
        }
        if (va2Var.I == null && va2Var.O == null && va2Var.J == null && va2Var.K == null && va2Var.R == null) {
            i4 = -2;
        } else {
            grb grbVar = new grb(i2, va2Var.resourceProvider, context2);
            va2Var.Q = grbVar;
            if (va2Var.R != null) {
                grbVar.setText(qf6.L0(2131750540));
            } else {
                grbVar.setFixedSize(i2);
            }
            i4 = -2;
            u1Var.addView(va2Var.Q, sye.o(i3, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        va2Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(va2Var.S, sye.o(i3, i4));
        final byte b13 = 8;
        if (va2Var.x0 != null) {
            qqb qqbVar14 = new qqb(context2);
            va2Var.Y = qqbVar14;
            fg0 L0 = wtb.L0(false);
            int i12 = wtb.i6;
            uub.Q(qqbVar14, L0, qubVar, uub.M(i12));
            qqb qqbVar15 = va2Var.Y;
            if (!oe2.T(va2Var.x0)) {
                TLRPC.Chat chat5 = va2Var.x0;
                if (!chat5.creator && (!oe2.N(chat5) || !oe2.d(va2Var.x0))) {
                    i5 = 8;
                    qqbVar15.setVisibility(i5);
                    final byte b14 = 21;
                    va2Var.Y.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                        public final /* synthetic */ va2 b;

                        {
                            this.b = va2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b14;
                            byte b52 = 4;
                            er5 er5Var = null;
                            va2 va2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", va2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    sh2 sh2Var = new sh2(bundle);
                                    sh2Var.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var);
                                    break;
                                case 1:
                                    sa2 sa2Var = va2Var4.R0;
                                    long j32 = va2Var4.C0;
                                    if (!va2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", va2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    sh2 sh2Var2 = new sh2(bundle2);
                                    sh2Var2.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var2);
                                    break;
                                case 3:
                                    va2Var4.presentFragment(new pv0(va2Var4.w0));
                                    break;
                                case 4:
                                    va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                    break;
                                case 5:
                                    va2Var4.presentFragment(new yg1(va2Var4.x0));
                                    break;
                                case 6:
                                    va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", va2Var4.C0);
                                    va2Var4.presentFragment(new xf1(bundle3));
                                    break;
                                case 8:
                                    va2Var4.presentFragment(new cc(va2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                    break;
                                case 12:
                                    va2Var4.n0();
                                    break;
                                case 13:
                                    va2Var4.i0();
                                    break;
                                case 14:
                                    va2 va2Var5 = this.b;
                                    rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(va2Var4)) {
                                        wg6 wg6Var = new wg6(4);
                                        wg6Var.m0 = -va2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                        va2Var4.presentFragment(wg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = va2Var4.w0;
                                    qqb qqbVar72 = va2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                    kb2 kb2Var = new kb2(null);
                                    kb2Var.N = new ArrayList();
                                    kb2Var.O = new ArrayList();
                                    kb2Var.Q = new ArrayList();
                                    kb2Var.d0 = true;
                                    kb2Var.g0 = new ArrayList();
                                    kb2Var.p0 = new HashMap();
                                    kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                    kb2Var.t0 = false;
                                    kb2Var.a0 = j42;
                                    kb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                    kb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            kb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            kb2Var.d0(false);
                                        }
                                    }
                                    va2Var4.presentFragment(kb2Var);
                                    break;
                                case 17:
                                    long j5 = va2Var4.w0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.P = false;
                                    dc2Var.Q = false;
                                    dc2Var.F = j5;
                                    TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    dc2Var.f = M02;
                                    dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                    dc2Var.h = va2Var4.y0;
                                    va2Var4.presentFragment(dc2Var);
                                    break;
                                case 18:
                                    oo8 oo8Var = new oo8(va2Var4.w0);
                                    oo8Var.s = new pa2(va2Var4, b52);
                                    va2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    va2Var4.f0();
                                    break;
                                case 20:
                                    zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                    zf5Var.c = va2Var4.M0;
                                    zf5Var.m0 = va2Var4;
                                    va2Var4.presentFragment(zf5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", va2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                    sh2 sh2Var3 = new sh2(bundle4);
                                    sh2Var3.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var3);
                                    break;
                                case 22:
                                    do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                    do6Var.m0(chatFull8, chatFull8.exported_invite);
                                    va2Var4.presentFragment(do6Var);
                                    break;
                                case 23:
                                    if (!oe2.V(va2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", va2Var4.w0);
                                        ve2 ve2Var = new ve2(bundle5);
                                        TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                        ve2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ve2Var.a == null) {
                                                ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                            }
                                            ve2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ve2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ve2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ve2Var.w = (byte) 1;
                                            }
                                        }
                                        va2Var4.presentFragment(ve2Var);
                                        break;
                                    } else {
                                        va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = x07.j(9, "chatMode");
                                    j6.putLong("chat_id", va2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                    va2Var4.presentFragment(new cw1(j6));
                                    break;
                            }
                        }
                    });
                    qqb qqbVar16 = new qqb(context2);
                    va2Var.W = qqbVar16;
                    uub.Q(qqbVar16, wtb.L0(false), qubVar, uub.M(i12));
                    final byte b15 = 22;
                    va2Var.W.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                        public final /* synthetic */ va2 b;

                        {
                            this.b = va2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b15;
                            byte b52 = 4;
                            er5 er5Var = null;
                            va2 va2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", va2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    sh2 sh2Var = new sh2(bundle);
                                    sh2Var.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var);
                                    break;
                                case 1:
                                    sa2 sa2Var = va2Var4.R0;
                                    long j32 = va2Var4.C0;
                                    if (!va2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", va2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    sh2 sh2Var2 = new sh2(bundle2);
                                    sh2Var2.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var2);
                                    break;
                                case 3:
                                    va2Var4.presentFragment(new pv0(va2Var4.w0));
                                    break;
                                case 4:
                                    va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                    break;
                                case 5:
                                    va2Var4.presentFragment(new yg1(va2Var4.x0));
                                    break;
                                case 6:
                                    va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", va2Var4.C0);
                                    va2Var4.presentFragment(new xf1(bundle3));
                                    break;
                                case 8:
                                    va2Var4.presentFragment(new cc(va2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                    break;
                                case 12:
                                    va2Var4.n0();
                                    break;
                                case 13:
                                    va2Var4.i0();
                                    break;
                                case 14:
                                    va2 va2Var5 = this.b;
                                    rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(va2Var4)) {
                                        wg6 wg6Var = new wg6(4);
                                        wg6Var.m0 = -va2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                        va2Var4.presentFragment(wg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = va2Var4.w0;
                                    qqb qqbVar72 = va2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                    kb2 kb2Var = new kb2(null);
                                    kb2Var.N = new ArrayList();
                                    kb2Var.O = new ArrayList();
                                    kb2Var.Q = new ArrayList();
                                    kb2Var.d0 = true;
                                    kb2Var.g0 = new ArrayList();
                                    kb2Var.p0 = new HashMap();
                                    kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                    kb2Var.t0 = false;
                                    kb2Var.a0 = j42;
                                    kb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                    kb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            kb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            kb2Var.d0(false);
                                        }
                                    }
                                    va2Var4.presentFragment(kb2Var);
                                    break;
                                case 17:
                                    long j5 = va2Var4.w0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.P = false;
                                    dc2Var.Q = false;
                                    dc2Var.F = j5;
                                    TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    dc2Var.f = M02;
                                    dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                    dc2Var.h = va2Var4.y0;
                                    va2Var4.presentFragment(dc2Var);
                                    break;
                                case 18:
                                    oo8 oo8Var = new oo8(va2Var4.w0);
                                    oo8Var.s = new pa2(va2Var4, b52);
                                    va2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    va2Var4.f0();
                                    break;
                                case 20:
                                    zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                    zf5Var.c = va2Var4.M0;
                                    zf5Var.m0 = va2Var4;
                                    va2Var4.presentFragment(zf5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", va2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                    sh2 sh2Var3 = new sh2(bundle4);
                                    sh2Var3.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var3);
                                    break;
                                case 22:
                                    do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                    do6Var.m0(chatFull8, chatFull8.exported_invite);
                                    va2Var4.presentFragment(do6Var);
                                    break;
                                case 23:
                                    if (!oe2.V(va2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", va2Var4.w0);
                                        ve2 ve2Var = new ve2(bundle5);
                                        TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                        ve2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ve2Var.a == null) {
                                                ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                            }
                                            ve2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ve2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ve2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ve2Var.w = (byte) 1;
                                            }
                                        }
                                        va2Var4.presentFragment(ve2Var);
                                        break;
                                    } else {
                                        va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = x07.j(9, "chatMode");
                                    j6.putLong("chat_id", va2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                    va2Var4.presentFragment(new cw1(j6));
                                    break;
                            }
                        }
                    });
                    qqb qqbVar17 = new qqb(context2);
                    va2Var.P = qqbVar17;
                    uub.Q(qqbVar17, wtb.L0(false), qubVar, uub.M(i12));
                    final byte b16 = 23;
                    va2Var.P.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                        public final /* synthetic */ va2 b;

                        {
                            this.b = va2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b16;
                            byte b52 = 4;
                            er5 er5Var = null;
                            va2 va2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", va2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    sh2 sh2Var = new sh2(bundle);
                                    sh2Var.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var);
                                    break;
                                case 1:
                                    sa2 sa2Var = va2Var4.R0;
                                    long j32 = va2Var4.C0;
                                    if (!va2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", va2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    sh2 sh2Var2 = new sh2(bundle2);
                                    sh2Var2.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var2);
                                    break;
                                case 3:
                                    va2Var4.presentFragment(new pv0(va2Var4.w0));
                                    break;
                                case 4:
                                    va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                    break;
                                case 5:
                                    va2Var4.presentFragment(new yg1(va2Var4.x0));
                                    break;
                                case 6:
                                    va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", va2Var4.C0);
                                    va2Var4.presentFragment(new xf1(bundle3));
                                    break;
                                case 8:
                                    va2Var4.presentFragment(new cc(va2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                    break;
                                case 12:
                                    va2Var4.n0();
                                    break;
                                case 13:
                                    va2Var4.i0();
                                    break;
                                case 14:
                                    va2 va2Var5 = this.b;
                                    rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(va2Var4)) {
                                        wg6 wg6Var = new wg6(4);
                                        wg6Var.m0 = -va2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                        va2Var4.presentFragment(wg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = va2Var4.w0;
                                    qqb qqbVar72 = va2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                    kb2 kb2Var = new kb2(null);
                                    kb2Var.N = new ArrayList();
                                    kb2Var.O = new ArrayList();
                                    kb2Var.Q = new ArrayList();
                                    kb2Var.d0 = true;
                                    kb2Var.g0 = new ArrayList();
                                    kb2Var.p0 = new HashMap();
                                    kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                    kb2Var.t0 = false;
                                    kb2Var.a0 = j42;
                                    kb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                    kb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            kb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            kb2Var.d0(false);
                                        }
                                    }
                                    va2Var4.presentFragment(kb2Var);
                                    break;
                                case 17:
                                    long j5 = va2Var4.w0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.P = false;
                                    dc2Var.Q = false;
                                    dc2Var.F = j5;
                                    TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    dc2Var.f = M02;
                                    dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                    dc2Var.h = va2Var4.y0;
                                    va2Var4.presentFragment(dc2Var);
                                    break;
                                case 18:
                                    oo8 oo8Var = new oo8(va2Var4.w0);
                                    oo8Var.s = new pa2(va2Var4, b52);
                                    va2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    va2Var4.f0();
                                    break;
                                case 20:
                                    zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                    zf5Var.c = va2Var4.M0;
                                    zf5Var.m0 = va2Var4;
                                    va2Var4.presentFragment(zf5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", va2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                    sh2 sh2Var3 = new sh2(bundle4);
                                    sh2Var3.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var3);
                                    break;
                                case 22:
                                    do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                    do6Var.m0(chatFull8, chatFull8.exported_invite);
                                    va2Var4.presentFragment(do6Var);
                                    break;
                                case 23:
                                    if (!oe2.V(va2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", va2Var4.w0);
                                        ve2 ve2Var = new ve2(bundle5);
                                        TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                        ve2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ve2Var.a == null) {
                                                ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                            }
                                            ve2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ve2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ve2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ve2Var.w = (byte) 1;
                                            }
                                        }
                                        va2Var4.presentFragment(ve2Var);
                                        break;
                                    } else {
                                        va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = x07.j(9, "chatMode");
                                    j6.putLong("chat_id", va2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                    va2Var4.presentFragment(new cw1(j6));
                                    break;
                            }
                        }
                    });
                    if (oe2.y(28, va2Var.x0)) {
                        qqb qqbVar18 = new qqb(context2);
                        va2Var.f0 = qqbVar18;
                        uub.Q(qqbVar18, wtb.L0(false), qubVar, uub.M(i12));
                        final byte b17 = 24;
                        va2Var.f0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                            public final /* synthetic */ va2 b;

                            {
                                this.b = va2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b17;
                                byte b52 = 4;
                                er5 er5Var = null;
                                va2 va2Var4 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", va2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        sh2 sh2Var = new sh2(bundle);
                                        sh2Var.B0(va2Var4.y0);
                                        va2Var4.presentFragment(sh2Var);
                                        break;
                                    case 1:
                                        sa2 sa2Var = va2Var4.R0;
                                        long j32 = va2Var4.C0;
                                        if (!va2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, va2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                                    if (chatFull5 != null) {
                                                        TLRPC.Photo photo = chatFull5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, va2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", va2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        sh2 sh2Var2 = new sh2(bundle2);
                                        sh2Var2.B0(va2Var4.y0);
                                        va2Var4.presentFragment(sh2Var2);
                                        break;
                                    case 3:
                                        va2Var4.presentFragment(new pv0(va2Var4.w0));
                                        break;
                                    case 4:
                                        va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                        break;
                                    case 5:
                                        va2Var4.presentFragment(new yg1(va2Var4.x0));
                                        break;
                                    case 6:
                                        va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", va2Var4.C0);
                                        va2Var4.presentFragment(new xf1(bundle3));
                                        break;
                                    case 8:
                                        va2Var4.presentFragment(new cc(va2Var4.C0));
                                        break;
                                    case 9:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                        break;
                                    case 12:
                                        va2Var4.n0();
                                        break;
                                    case 13:
                                        va2Var4.i0();
                                        break;
                                    case 14:
                                        va2 va2Var5 = this.b;
                                        rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (pl.J1(va2Var4)) {
                                            wg6 wg6Var = new wg6(4);
                                            wg6Var.m0 = -va2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                            va2Var4.presentFragment(wg6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = va2Var4.w0;
                                        qqb qqbVar72 = va2Var4.I;
                                        boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                        kb2 kb2Var = new kb2(null);
                                        kb2Var.N = new ArrayList();
                                        kb2Var.O = new ArrayList();
                                        kb2Var.Q = new ArrayList();
                                        kb2Var.d0 = true;
                                        kb2Var.g0 = new ArrayList();
                                        kb2Var.p0 = new HashMap();
                                        kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                        kb2Var.t0 = false;
                                        kb2Var.a0 = j42;
                                        kb2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                        kb2Var.Z = chatFull7;
                                        if (chatFull7 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                kb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                kb2Var.d0(false);
                                            }
                                        }
                                        va2Var4.presentFragment(kb2Var);
                                        break;
                                    case 17:
                                        long j5 = va2Var4.w0;
                                        dc2 dc2Var = new dc2(null);
                                        dc2Var.w = new ArrayList();
                                        dc2Var.P = false;
                                        dc2Var.Q = false;
                                        dc2Var.F = j5;
                                        TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        dc2Var.f = M02;
                                        dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                        dc2Var.h = va2Var4.y0;
                                        va2Var4.presentFragment(dc2Var);
                                        break;
                                    case 18:
                                        oo8 oo8Var = new oo8(va2Var4.w0);
                                        oo8Var.s = new pa2(va2Var4, b52);
                                        va2Var4.presentFragment(oo8Var);
                                        break;
                                    case 19:
                                        va2Var4.f0();
                                        break;
                                    case 20:
                                        zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                        zf5Var.c = va2Var4.M0;
                                        zf5Var.m0 = va2Var4;
                                        va2Var4.presentFragment(zf5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", va2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                        sh2 sh2Var3 = new sh2(bundle4);
                                        sh2Var3.B0(va2Var4.y0);
                                        va2Var4.presentFragment(sh2Var3);
                                        break;
                                    case 22:
                                        do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                        do6Var.m0(chatFull8, chatFull8.exported_invite);
                                        va2Var4.presentFragment(do6Var);
                                        break;
                                    case 23:
                                        if (!oe2.V(va2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", va2Var4.w0);
                                            ve2 ve2Var = new ve2(bundle5);
                                            TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                            ve2Var.b = chatFull9;
                                            if (chatFull9 != null) {
                                                if (ve2Var.a == null) {
                                                    ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                                }
                                                ve2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ve2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ve2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ve2Var.w = (byte) 1;
                                                }
                                            }
                                            va2Var4.presentFragment(ve2Var);
                                            break;
                                        } else {
                                            va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = x07.j(9, "chatMode");
                                        j6.putLong("chat_id", va2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                        va2Var4.presentFragment(new cw1(j6));
                                        break;
                                }
                            }
                        });
                        va2Var.d0();
                    }
                    qqb qqbVar19 = new qqb(context2);
                    va2Var.X = qqbVar19;
                    final byte b18 = 0;
                    uub.Q(qqbVar19, wtb.L0(false), qubVar, uub.M(i12));
                    va2Var.X.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                        public final /* synthetic */ va2 b;

                        {
                            this.b = va2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b18;
                            byte b52 = 4;
                            er5 er5Var = null;
                            va2 va2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", va2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    sh2 sh2Var = new sh2(bundle);
                                    sh2Var.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var);
                                    break;
                                case 1:
                                    sa2 sa2Var = va2Var4.R0;
                                    long j32 = va2Var4.C0;
                                    if (!va2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", va2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    sh2 sh2Var2 = new sh2(bundle2);
                                    sh2Var2.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var2);
                                    break;
                                case 3:
                                    va2Var4.presentFragment(new pv0(va2Var4.w0));
                                    break;
                                case 4:
                                    va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                    break;
                                case 5:
                                    va2Var4.presentFragment(new yg1(va2Var4.x0));
                                    break;
                                case 6:
                                    va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", va2Var4.C0);
                                    va2Var4.presentFragment(new xf1(bundle3));
                                    break;
                                case 8:
                                    va2Var4.presentFragment(new cc(va2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                    break;
                                case 12:
                                    va2Var4.n0();
                                    break;
                                case 13:
                                    va2Var4.i0();
                                    break;
                                case 14:
                                    va2 va2Var5 = this.b;
                                    rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(va2Var4)) {
                                        wg6 wg6Var = new wg6(4);
                                        wg6Var.m0 = -va2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                        va2Var4.presentFragment(wg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = va2Var4.w0;
                                    qqb qqbVar72 = va2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                    kb2 kb2Var = new kb2(null);
                                    kb2Var.N = new ArrayList();
                                    kb2Var.O = new ArrayList();
                                    kb2Var.Q = new ArrayList();
                                    kb2Var.d0 = true;
                                    kb2Var.g0 = new ArrayList();
                                    kb2Var.p0 = new HashMap();
                                    kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                    kb2Var.t0 = false;
                                    kb2Var.a0 = j42;
                                    kb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                    kb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            kb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            kb2Var.d0(false);
                                        }
                                    }
                                    va2Var4.presentFragment(kb2Var);
                                    break;
                                case 17:
                                    long j5 = va2Var4.w0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.P = false;
                                    dc2Var.Q = false;
                                    dc2Var.F = j5;
                                    TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    dc2Var.f = M02;
                                    dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                    dc2Var.h = va2Var4.y0;
                                    va2Var4.presentFragment(dc2Var);
                                    break;
                                case 18:
                                    oo8 oo8Var = new oo8(va2Var4.w0);
                                    oo8Var.s = new pa2(va2Var4, b52);
                                    va2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    va2Var4.f0();
                                    break;
                                case 20:
                                    zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                    zf5Var.c = va2Var4.M0;
                                    zf5Var.m0 = va2Var4;
                                    va2Var4.presentFragment(zf5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", va2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                    sh2 sh2Var3 = new sh2(bundle4);
                                    sh2Var3.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var3);
                                    break;
                                case 22:
                                    do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                    do6Var.m0(chatFull8, chatFull8.exported_invite);
                                    va2Var4.presentFragment(do6Var);
                                    break;
                                case 23:
                                    if (!oe2.V(va2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", va2Var4.w0);
                                        ve2 ve2Var = new ve2(bundle5);
                                        TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                        ve2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ve2Var.a == null) {
                                                ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                            }
                                            ve2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ve2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ve2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ve2Var.w = (byte) 1;
                                            }
                                        }
                                        va2Var4.presentFragment(ve2Var);
                                        break;
                                    } else {
                                        va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = x07.j(9, "chatMode");
                                    j6.putLong("chat_id", va2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                    va2Var4.presentFragment(new cw1(j6));
                                    break;
                            }
                        }
                    });
                    qqb qqbVar20 = new qqb(context2);
                    va2Var.U = qqbVar20;
                    uub.Q(qqbVar20, wtb.L0(false), qubVar, uub.M(i12));
                    final byte b19 = 2;
                    va2Var.U.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                        public final /* synthetic */ va2 b;

                        {
                            this.b = va2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b19;
                            byte b52 = 4;
                            er5 er5Var = null;
                            va2 va2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", va2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    sh2 sh2Var = new sh2(bundle);
                                    sh2Var.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var);
                                    break;
                                case 1:
                                    sa2 sa2Var = va2Var4.R0;
                                    long j32 = va2Var4.C0;
                                    if (!va2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", va2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    sh2 sh2Var2 = new sh2(bundle2);
                                    sh2Var2.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var2);
                                    break;
                                case 3:
                                    va2Var4.presentFragment(new pv0(va2Var4.w0));
                                    break;
                                case 4:
                                    va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                    break;
                                case 5:
                                    va2Var4.presentFragment(new yg1(va2Var4.x0));
                                    break;
                                case 6:
                                    va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", va2Var4.C0);
                                    va2Var4.presentFragment(new xf1(bundle3));
                                    break;
                                case 8:
                                    va2Var4.presentFragment(new cc(va2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                    break;
                                case 12:
                                    va2Var4.n0();
                                    break;
                                case 13:
                                    va2Var4.i0();
                                    break;
                                case 14:
                                    va2 va2Var5 = this.b;
                                    rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(va2Var4)) {
                                        wg6 wg6Var = new wg6(4);
                                        wg6Var.m0 = -va2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                        va2Var4.presentFragment(wg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = va2Var4.w0;
                                    qqb qqbVar72 = va2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                    kb2 kb2Var = new kb2(null);
                                    kb2Var.N = new ArrayList();
                                    kb2Var.O = new ArrayList();
                                    kb2Var.Q = new ArrayList();
                                    kb2Var.d0 = true;
                                    kb2Var.g0 = new ArrayList();
                                    kb2Var.p0 = new HashMap();
                                    kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                    kb2Var.t0 = false;
                                    kb2Var.a0 = j42;
                                    kb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                    kb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            kb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            kb2Var.d0(false);
                                        }
                                    }
                                    va2Var4.presentFragment(kb2Var);
                                    break;
                                case 17:
                                    long j5 = va2Var4.w0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.P = false;
                                    dc2Var.Q = false;
                                    dc2Var.F = j5;
                                    TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    dc2Var.f = M02;
                                    dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                    dc2Var.h = va2Var4.y0;
                                    va2Var4.presentFragment(dc2Var);
                                    break;
                                case 18:
                                    oo8 oo8Var = new oo8(va2Var4.w0);
                                    oo8Var.s = new pa2(va2Var4, b52);
                                    va2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    va2Var4.f0();
                                    break;
                                case 20:
                                    zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                    zf5Var.c = va2Var4.M0;
                                    zf5Var.m0 = va2Var4;
                                    va2Var4.presentFragment(zf5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", va2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                    sh2 sh2Var3 = new sh2(bundle4);
                                    sh2Var3.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var3);
                                    break;
                                case 22:
                                    do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                    do6Var.m0(chatFull8, chatFull8.exported_invite);
                                    va2Var4.presentFragment(do6Var);
                                    break;
                                case 23:
                                    if (!oe2.V(va2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", va2Var4.w0);
                                        ve2 ve2Var = new ve2(bundle5);
                                        TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                        ve2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ve2Var.a == null) {
                                                ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                            }
                                            ve2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ve2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ve2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ve2Var.w = (byte) 1;
                                            }
                                        }
                                        va2Var4.presentFragment(ve2Var);
                                        break;
                                    } else {
                                        va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = x07.j(9, "chatMode");
                                    j6.putLong("chat_id", va2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                    va2Var4.presentFragment(new cw1(j6));
                                    break;
                            }
                        }
                    });
                    if (!oe2.V(va2Var.x0)) {
                        qqb qqbVar21 = new qqb(context2);
                        va2Var.V = qqbVar21;
                        uub.Q(qqbVar21, wtb.L0(false), qubVar, uub.M(i12));
                        final byte b20 = 3;
                        va2Var.V.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                            public final /* synthetic */ va2 b;

                            {
                                this.b = va2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b20;
                                byte b52 = 4;
                                er5 er5Var = null;
                                va2 va2Var4 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", va2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        sh2 sh2Var = new sh2(bundle);
                                        sh2Var.B0(va2Var4.y0);
                                        va2Var4.presentFragment(sh2Var);
                                        break;
                                    case 1:
                                        sa2 sa2Var = va2Var4.R0;
                                        long j32 = va2Var4.C0;
                                        if (!va2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, va2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                                    if (chatFull5 != null) {
                                                        TLRPC.Photo photo = chatFull5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, va2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", va2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        sh2 sh2Var2 = new sh2(bundle2);
                                        sh2Var2.B0(va2Var4.y0);
                                        va2Var4.presentFragment(sh2Var2);
                                        break;
                                    case 3:
                                        va2Var4.presentFragment(new pv0(va2Var4.w0));
                                        break;
                                    case 4:
                                        va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                        break;
                                    case 5:
                                        va2Var4.presentFragment(new yg1(va2Var4.x0));
                                        break;
                                    case 6:
                                        va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", va2Var4.C0);
                                        va2Var4.presentFragment(new xf1(bundle3));
                                        break;
                                    case 8:
                                        va2Var4.presentFragment(new cc(va2Var4.C0));
                                        break;
                                    case 9:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                        break;
                                    case 12:
                                        va2Var4.n0();
                                        break;
                                    case 13:
                                        va2Var4.i0();
                                        break;
                                    case 14:
                                        va2 va2Var5 = this.b;
                                        rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (pl.J1(va2Var4)) {
                                            wg6 wg6Var = new wg6(4);
                                            wg6Var.m0 = -va2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                            va2Var4.presentFragment(wg6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = va2Var4.w0;
                                        qqb qqbVar72 = va2Var4.I;
                                        boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                        kb2 kb2Var = new kb2(null);
                                        kb2Var.N = new ArrayList();
                                        kb2Var.O = new ArrayList();
                                        kb2Var.Q = new ArrayList();
                                        kb2Var.d0 = true;
                                        kb2Var.g0 = new ArrayList();
                                        kb2Var.p0 = new HashMap();
                                        kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                        kb2Var.t0 = false;
                                        kb2Var.a0 = j42;
                                        kb2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                        kb2Var.Z = chatFull7;
                                        if (chatFull7 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                kb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                kb2Var.d0(false);
                                            }
                                        }
                                        va2Var4.presentFragment(kb2Var);
                                        break;
                                    case 17:
                                        long j5 = va2Var4.w0;
                                        dc2 dc2Var = new dc2(null);
                                        dc2Var.w = new ArrayList();
                                        dc2Var.P = false;
                                        dc2Var.Q = false;
                                        dc2Var.F = j5;
                                        TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        dc2Var.f = M02;
                                        dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                        dc2Var.h = va2Var4.y0;
                                        va2Var4.presentFragment(dc2Var);
                                        break;
                                    case 18:
                                        oo8 oo8Var = new oo8(va2Var4.w0);
                                        oo8Var.s = new pa2(va2Var4, b52);
                                        va2Var4.presentFragment(oo8Var);
                                        break;
                                    case 19:
                                        va2Var4.f0();
                                        break;
                                    case 20:
                                        zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                        zf5Var.c = va2Var4.M0;
                                        zf5Var.m0 = va2Var4;
                                        va2Var4.presentFragment(zf5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", va2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                        sh2 sh2Var3 = new sh2(bundle4);
                                        sh2Var3.B0(va2Var4.y0);
                                        va2Var4.presentFragment(sh2Var3);
                                        break;
                                    case 22:
                                        do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                        do6Var.m0(chatFull8, chatFull8.exported_invite);
                                        va2Var4.presentFragment(do6Var);
                                        break;
                                    case 23:
                                        if (!oe2.V(va2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", va2Var4.w0);
                                            ve2 ve2Var = new ve2(bundle5);
                                            TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                            ve2Var.b = chatFull9;
                                            if (chatFull9 != null) {
                                                if (ve2Var.a == null) {
                                                    ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                                }
                                                ve2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ve2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ve2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ve2Var.w = (byte) 1;
                                                }
                                            }
                                            va2Var4.presentFragment(ve2Var);
                                            break;
                                        } else {
                                            va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = x07.j(9, "chatMode");
                                        j6.putLong("chat_id", va2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                        va2Var4.presentFragment(new cw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    qqb qqbVar22 = new qqb(context2);
                    va2Var.a0 = qqbVar22;
                    qqbVar22.o(R.drawable.menu_feature_premium, b0(qf6.L0(2131752438)), false);
                    uub.Q(va2Var.a0, wtb.L0(false), qubVar, uub.M(i12));
                    final byte b21 = 4;
                    va2Var.a0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                        public final /* synthetic */ va2 b;

                        {
                            this.b = va2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b21;
                            byte b52 = 4;
                            er5 er5Var = null;
                            va2 va2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", va2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    sh2 sh2Var = new sh2(bundle);
                                    sh2Var.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var);
                                    break;
                                case 1:
                                    sa2 sa2Var = va2Var4.R0;
                                    long j32 = va2Var4.C0;
                                    if (!va2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", va2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    sh2 sh2Var2 = new sh2(bundle2);
                                    sh2Var2.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var2);
                                    break;
                                case 3:
                                    va2Var4.presentFragment(new pv0(va2Var4.w0));
                                    break;
                                case 4:
                                    va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                    break;
                                case 5:
                                    va2Var4.presentFragment(new yg1(va2Var4.x0));
                                    break;
                                case 6:
                                    va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", va2Var4.C0);
                                    va2Var4.presentFragment(new xf1(bundle3));
                                    break;
                                case 8:
                                    va2Var4.presentFragment(new cc(va2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                    break;
                                case 12:
                                    va2Var4.n0();
                                    break;
                                case 13:
                                    va2Var4.i0();
                                    break;
                                case 14:
                                    va2 va2Var5 = this.b;
                                    rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(va2Var4)) {
                                        wg6 wg6Var = new wg6(4);
                                        wg6Var.m0 = -va2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                        va2Var4.presentFragment(wg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = va2Var4.w0;
                                    qqb qqbVar72 = va2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                    kb2 kb2Var = new kb2(null);
                                    kb2Var.N = new ArrayList();
                                    kb2Var.O = new ArrayList();
                                    kb2Var.Q = new ArrayList();
                                    kb2Var.d0 = true;
                                    kb2Var.g0 = new ArrayList();
                                    kb2Var.p0 = new HashMap();
                                    kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                    kb2Var.t0 = false;
                                    kb2Var.a0 = j42;
                                    kb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                    kb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            kb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            kb2Var.d0(false);
                                        }
                                    }
                                    va2Var4.presentFragment(kb2Var);
                                    break;
                                case 17:
                                    long j5 = va2Var4.w0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.P = false;
                                    dc2Var.Q = false;
                                    dc2Var.F = j5;
                                    TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    dc2Var.f = M02;
                                    dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                    dc2Var.h = va2Var4.y0;
                                    va2Var4.presentFragment(dc2Var);
                                    break;
                                case 18:
                                    oo8 oo8Var = new oo8(va2Var4.w0);
                                    oo8Var.s = new pa2(va2Var4, b52);
                                    va2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    va2Var4.f0();
                                    break;
                                case 20:
                                    zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                    zf5Var.c = va2Var4.M0;
                                    zf5Var.m0 = va2Var4;
                                    va2Var4.presentFragment(zf5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", va2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                    sh2 sh2Var3 = new sh2(bundle4);
                                    sh2Var3.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var3);
                                    break;
                                case 22:
                                    do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                    do6Var.m0(chatFull8, chatFull8.exported_invite);
                                    va2Var4.presentFragment(do6Var);
                                    break;
                                case 23:
                                    if (!oe2.V(va2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", va2Var4.w0);
                                        ve2 ve2Var = new ve2(bundle5);
                                        TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                        ve2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ve2Var.a == null) {
                                                ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                            }
                                            ve2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ve2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ve2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ve2Var.w = (byte) 1;
                                            }
                                        }
                                        va2Var4.presentFragment(ve2Var);
                                        break;
                                    } else {
                                        va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = x07.j(9, "chatMode");
                                    j6.putLong("chat_id", va2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                    va2Var4.presentFragment(new cw1(j6));
                                    break;
                            }
                        }
                    });
                    va2Var.a0.setVisibility(8);
                    if (!oe2.T(va2Var.x0) || va2Var.x0.gigagroup) {
                        qqb qqbVar23 = new qqb(context2);
                        va2Var.Z = qqbVar23;
                        qqbVar23.o(R.drawable.msg_log, qf6.L0(2131751036), false);
                        uub.Q(va2Var.Z, wtb.L0(false), qubVar, uub.M(i12));
                        final byte b22 = 5;
                        va2Var.Z.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                            public final /* synthetic */ va2 b;

                            {
                                this.b = va2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b22;
                                byte b52 = 4;
                                er5 er5Var = null;
                                va2 va2Var4 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", va2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        sh2 sh2Var = new sh2(bundle);
                                        sh2Var.B0(va2Var4.y0);
                                        va2Var4.presentFragment(sh2Var);
                                        break;
                                    case 1:
                                        sa2 sa2Var = va2Var4.R0;
                                        long j32 = va2Var4.C0;
                                        if (!va2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, va2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                                    if (chatFull5 != null) {
                                                        TLRPC.Photo photo = chatFull5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, va2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", va2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        sh2 sh2Var2 = new sh2(bundle2);
                                        sh2Var2.B0(va2Var4.y0);
                                        va2Var4.presentFragment(sh2Var2);
                                        break;
                                    case 3:
                                        va2Var4.presentFragment(new pv0(va2Var4.w0));
                                        break;
                                    case 4:
                                        va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                        break;
                                    case 5:
                                        va2Var4.presentFragment(new yg1(va2Var4.x0));
                                        break;
                                    case 6:
                                        va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", va2Var4.C0);
                                        va2Var4.presentFragment(new xf1(bundle3));
                                        break;
                                    case 8:
                                        va2Var4.presentFragment(new cc(va2Var4.C0));
                                        break;
                                    case 9:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                        break;
                                    case 12:
                                        va2Var4.n0();
                                        break;
                                    case 13:
                                        va2Var4.i0();
                                        break;
                                    case 14:
                                        va2 va2Var5 = this.b;
                                        rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (pl.J1(va2Var4)) {
                                            wg6 wg6Var = new wg6(4);
                                            wg6Var.m0 = -va2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                            va2Var4.presentFragment(wg6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = va2Var4.w0;
                                        qqb qqbVar72 = va2Var4.I;
                                        boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                        kb2 kb2Var = new kb2(null);
                                        kb2Var.N = new ArrayList();
                                        kb2Var.O = new ArrayList();
                                        kb2Var.Q = new ArrayList();
                                        kb2Var.d0 = true;
                                        kb2Var.g0 = new ArrayList();
                                        kb2Var.p0 = new HashMap();
                                        kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                        kb2Var.t0 = false;
                                        kb2Var.a0 = j42;
                                        kb2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                        kb2Var.Z = chatFull7;
                                        if (chatFull7 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                kb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                kb2Var.d0(false);
                                            }
                                        }
                                        va2Var4.presentFragment(kb2Var);
                                        break;
                                    case 17:
                                        long j5 = va2Var4.w0;
                                        dc2 dc2Var = new dc2(null);
                                        dc2Var.w = new ArrayList();
                                        dc2Var.P = false;
                                        dc2Var.Q = false;
                                        dc2Var.F = j5;
                                        TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        dc2Var.f = M02;
                                        dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                        dc2Var.h = va2Var4.y0;
                                        va2Var4.presentFragment(dc2Var);
                                        break;
                                    case 18:
                                        oo8 oo8Var = new oo8(va2Var4.w0);
                                        oo8Var.s = new pa2(va2Var4, b52);
                                        va2Var4.presentFragment(oo8Var);
                                        break;
                                    case 19:
                                        va2Var4.f0();
                                        break;
                                    case 20:
                                        zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                        zf5Var.c = va2Var4.M0;
                                        zf5Var.m0 = va2Var4;
                                        va2Var4.presentFragment(zf5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", va2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                        sh2 sh2Var3 = new sh2(bundle4);
                                        sh2Var3.B0(va2Var4.y0);
                                        va2Var4.presentFragment(sh2Var3);
                                        break;
                                    case 22:
                                        do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                        do6Var.m0(chatFull8, chatFull8.exported_invite);
                                        va2Var4.presentFragment(do6Var);
                                        break;
                                    case 23:
                                        if (!oe2.V(va2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", va2Var4.w0);
                                            ve2 ve2Var = new ve2(bundle5);
                                            TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                            ve2Var.b = chatFull9;
                                            if (chatFull9 != null) {
                                                if (ve2Var.a == null) {
                                                    ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                                }
                                                ve2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ve2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ve2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ve2Var.w = (byte) 1;
                                                }
                                            }
                                            va2Var4.presentFragment(ve2Var);
                                            break;
                                        } else {
                                            va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = x07.j(9, "chatMode");
                                        j6.putLong("chat_id", va2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                        va2Var4.presentFragment(new cw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    if (oe2.R(va2Var.x0)) {
                        qqb qqbVar24 = new qqb(context2);
                        va2Var.b0 = qqbVar24;
                        qqbVar24.o(R.drawable.msg_stats, qf6.L0(2131744531), true);
                        uub.Q(va2Var.b0, wtb.L0(false), qubVar, uub.M(i12));
                        final byte b23 = 6;
                        va2Var.b0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                            public final /* synthetic */ va2 b;

                            {
                                this.b = va2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b42 = b23;
                                byte b52 = 4;
                                er5 er5Var = null;
                                va2 va2Var4 = this.b;
                                switch (b42) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", va2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        sh2 sh2Var = new sh2(bundle);
                                        sh2Var.B0(va2Var4.y0);
                                        va2Var4.presentFragment(sh2Var);
                                        break;
                                    case 1:
                                        sa2 sa2Var = va2Var4.R0;
                                        long j32 = va2Var4.C0;
                                        if (!va2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, va2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                                    if (chatFull5 != null) {
                                                        TLRPC.Photo photo = chatFull5.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, va2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", va2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        sh2 sh2Var2 = new sh2(bundle2);
                                        sh2Var2.B0(va2Var4.y0);
                                        va2Var4.presentFragment(sh2Var2);
                                        break;
                                    case 3:
                                        va2Var4.presentFragment(new pv0(va2Var4.w0));
                                        break;
                                    case 4:
                                        va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                        break;
                                    case 5:
                                        va2Var4.presentFragment(new yg1(va2Var4.x0));
                                        break;
                                    case 6:
                                        va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", va2Var4.C0);
                                        va2Var4.presentFragment(new xf1(bundle3));
                                        break;
                                    case 8:
                                        va2Var4.presentFragment(new cc(va2Var4.C0));
                                        break;
                                    case 9:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                        break;
                                    case 12:
                                        va2Var4.n0();
                                        break;
                                    case 13:
                                        va2Var4.i0();
                                        break;
                                    case 14:
                                        va2 va2Var5 = this.b;
                                        rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (pl.J1(va2Var4)) {
                                            wg6 wg6Var = new wg6(4);
                                            wg6Var.m0 = -va2Var4.w0;
                                            TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                            if (chatFull6 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                            va2Var4.presentFragment(wg6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = va2Var4.w0;
                                        qqb qqbVar72 = va2Var4.I;
                                        boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                        kb2 kb2Var = new kb2(null);
                                        kb2Var.N = new ArrayList();
                                        kb2Var.O = new ArrayList();
                                        kb2Var.Q = new ArrayList();
                                        kb2Var.d0 = true;
                                        kb2Var.g0 = new ArrayList();
                                        kb2Var.p0 = new HashMap();
                                        kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                        kb2Var.t0 = false;
                                        kb2Var.a0 = j42;
                                        kb2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                        kb2Var.Z = chatFull7;
                                        if (chatFull7 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                kb2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                kb2Var.d0(false);
                                            }
                                        }
                                        va2Var4.presentFragment(kb2Var);
                                        break;
                                    case 17:
                                        long j5 = va2Var4.w0;
                                        dc2 dc2Var = new dc2(null);
                                        dc2Var.w = new ArrayList();
                                        dc2Var.P = false;
                                        dc2Var.Q = false;
                                        dc2Var.F = j5;
                                        TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        dc2Var.f = M02;
                                        dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                        dc2Var.h = va2Var4.y0;
                                        va2Var4.presentFragment(dc2Var);
                                        break;
                                    case 18:
                                        oo8 oo8Var = new oo8(va2Var4.w0);
                                        oo8Var.s = new pa2(va2Var4, b52);
                                        va2Var4.presentFragment(oo8Var);
                                        break;
                                    case 19:
                                        va2Var4.f0();
                                        break;
                                    case 20:
                                        zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                        zf5Var.c = va2Var4.M0;
                                        zf5Var.m0 = va2Var4;
                                        va2Var4.presentFragment(zf5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", va2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                        sh2 sh2Var3 = new sh2(bundle4);
                                        sh2Var3.B0(va2Var4.y0);
                                        va2Var4.presentFragment(sh2Var3);
                                        break;
                                    case 22:
                                        do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                        do6Var.m0(chatFull8, chatFull8.exported_invite);
                                        va2Var4.presentFragment(do6Var);
                                        break;
                                    case 23:
                                        if (!oe2.V(va2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", va2Var4.w0);
                                            ve2 ve2Var = new ve2(bundle5);
                                            TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                            ve2Var.b = chatFull9;
                                            if (chatFull9 != null) {
                                                if (ve2Var.a == null) {
                                                    ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                                }
                                                ve2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ve2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ve2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ve2Var.w = (byte) 1;
                                                }
                                            }
                                            va2Var4.presentFragment(ve2Var);
                                            break;
                                        } else {
                                            va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = x07.j(9, "chatMode");
                                        j6.putLong("chat_id", va2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                                        va2Var4.presentFragment(new cw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    va2Var.S.addView(va2Var.P, sye.o(i3, -2));
                    qqbVar = va2Var.f0;
                    if (qqbVar != null) {
                        va2Var.S.addView(qqbVar, sye.o(i3, -2));
                    }
                    if (!va2Var.J0 && !va2Var.x0.gigagroup) {
                        va2Var.S.addView(va2Var.Y, sye.o(i3, -2));
                    }
                    if (!va2Var.J0) {
                        va2Var.S.addView(va2Var.W, sye.o(i3, -2));
                    }
                    va2Var.S.addView(va2Var.X, sye.o(i3, -2));
                    va2Var.S.addView(va2Var.U, sye.o(i3, -2));
                    qqbVar2 = va2Var.V;
                    if (qqbVar2 != null && (chatFull2 = va2Var.y0) != null && chatFull2.requests_pending > 0) {
                        va2Var.S.addView(qqbVar2, sye.o(i3, -2));
                    }
                    if (va2Var.J0) {
                        va2Var.S.addView(va2Var.W, sye.o(i3, -2));
                    }
                    if (!va2Var.J0 || va2Var.x0.gigagroup) {
                        i6 = -2;
                        va2Var.S.addView(va2Var.Y, sye.o(i3, -2));
                    } else {
                        i6 = -2;
                    }
                    qqbVar3 = va2Var.b0;
                    if (qqbVar3 != null) {
                        va2Var.S.addView(qqbVar3, sye.o(i3, i6));
                    }
                    qqbVar4 = va2Var.Z;
                    if (qqbVar4 != null) {
                        va2Var.S.addView(qqbVar4, sye.o(i3, i6));
                    }
                    qqbVar5 = va2Var.a0;
                    if (qqbVar5 != null) {
                        va2Var.S.addView(qqbVar5, sye.o(i3, i6));
                    }
                    if (va2Var.a0 != null && va2Var.getMessagesController().n4.M2.f() && oe2.V(va2Var.x0)) {
                        va2Var.a0.setVisibility(0);
                    }
                    qqbVar6 = va2Var.Z;
                    if (qqbVar6 != null) {
                        qqb qqbVar25 = va2Var.a0;
                        qqbVar6.setNeedDivider(qqbVar25 != null && qqbVar25.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            qqbVar15.setVisibility(i5);
            final byte b142 = 21;
            va2Var.Y.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b142;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            qqb qqbVar162 = new qqb(context2);
            va2Var.W = qqbVar162;
            uub.Q(qqbVar162, wtb.L0(false), qubVar, uub.M(i12));
            final byte b152 = 22;
            va2Var.W.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b152;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            qqb qqbVar172 = new qqb(context2);
            va2Var.P = qqbVar172;
            uub.Q(qqbVar172, wtb.L0(false), qubVar, uub.M(i12));
            final byte b162 = 23;
            va2Var.P.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b162;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            if (oe2.y(28, va2Var.x0)) {
            }
            qqb qqbVar192 = new qqb(context2);
            va2Var.X = qqbVar192;
            final byte b182 = 0;
            uub.Q(qqbVar192, wtb.L0(false), qubVar, uub.M(i12));
            va2Var.X.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b182;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            qqb qqbVar202 = new qqb(context2);
            va2Var.U = qqbVar202;
            uub.Q(qqbVar202, wtb.L0(false), qubVar, uub.M(i12));
            final byte b192 = 2;
            va2Var.U.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b192;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            if (!oe2.V(va2Var.x0)) {
            }
            qqb qqbVar222 = new qqb(context2);
            va2Var.a0 = qqbVar222;
            qqbVar222.o(R.drawable.menu_feature_premium, b0(qf6.L0(2131752438)), false);
            uub.Q(va2Var.a0, wtb.L0(false), qubVar, uub.M(i12));
            final byte b212 = 4;
            va2Var.a0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b212;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            va2Var.a0.setVisibility(8);
            if (!oe2.T(va2Var.x0)) {
            }
            qqb qqbVar232 = new qqb(context2);
            va2Var.Z = qqbVar232;
            qqbVar232.o(R.drawable.msg_log, qf6.L0(2131751036), false);
            uub.Q(va2Var.Z, wtb.L0(false), qubVar, uub.M(i12));
            final byte b222 = 5;
            va2Var.Z.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b222;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            if (oe2.R(va2Var.x0)) {
            }
            va2Var.S.addView(va2Var.P, sye.o(i3, -2));
            qqbVar = va2Var.f0;
            if (qqbVar != null) {
            }
            if (!va2Var.J0) {
                va2Var.S.addView(va2Var.Y, sye.o(i3, -2));
            }
            if (!va2Var.J0) {
            }
            va2Var.S.addView(va2Var.X, sye.o(i3, -2));
            va2Var.S.addView(va2Var.U, sye.o(i3, -2));
            qqbVar2 = va2Var.V;
            if (qqbVar2 != null) {
                va2Var.S.addView(qqbVar2, sye.o(i3, -2));
            }
            if (va2Var.J0) {
            }
            if (va2Var.J0) {
            }
            i6 = -2;
            va2Var.S.addView(va2Var.Y, sye.o(i3, -2));
            qqbVar3 = va2Var.b0;
            if (qqbVar3 != null) {
            }
            qqbVar4 = va2Var.Z;
            if (qqbVar4 != null) {
            }
            qqbVar5 = va2Var.a0;
            if (qqbVar5 != null) {
            }
            if (va2Var.a0 != null) {
                va2Var.a0.setVisibility(0);
            }
            qqbVar6 = va2Var.Z;
            if (qqbVar6 != null) {
            }
        }
        if (va2Var.D0 != null) {
            qqb qqbVar26 = new qqb(context2);
            va2Var.l0 = qqbVar26;
            fg0 L02 = wtb.L0(false);
            int i13 = wtb.i6;
            uub.Q(qqbVar26, L02, qubVar, uub.M(i13));
            va2Var.l0.setPrioritizeTitleOverValue(true);
            va2Var.S.addView(va2Var.l0, sye.o(i3, -2));
            final byte b24 = 7;
            va2Var.l0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b24;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            va2Var.w0();
            qqb qqbVar27 = new qqb(context2);
            va2Var.o0 = qqbVar27;
            uub.Q(qqbVar27, wtb.L0(false), qubVar, uub.M(i13));
            va2Var.o0.s(b0(qf6.L0(2131754331)), charSequence, R.drawable.msg_shareout, true);
            va2Var.S.addView(va2Var.o0, sye.o(i3, -2));
            va2Var.o0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b13;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            va2Var.o0.h(45, va2Var.E0 == null, false);
            TLRPC.UserFull userFull = va2Var.E0;
            if (userFull != null) {
                qqb qqbVar28 = va2Var.o0;
                if (userFull.starref_program == null) {
                    format = qf6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r1.commission_permille / 10.0f));
                }
                qqbVar28.w(format, z2);
            }
            if (!va2Var.getMessagesController().n4.L2.f()) {
                va2Var.o0.setVisibility(8);
            }
            qqb qqbVar29 = new qqb(context2);
            va2Var.p0 = qqbVar29;
            uub.Q(qqbVar29, wtb.L0(false), qubVar, uub.M(i13));
            va2Var.p0.o(R.drawable.msg_log, qf6.L0(2131753077), true);
            va2Var.S.addView(va2Var.p0, sye.o(i3, -2));
            final byte b25 = 9;
            va2Var.p0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b25;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            qqb qqbVar30 = new qqb(context2);
            va2Var.q0 = qqbVar30;
            uub.Q(qqbVar30, wtb.L0(false), qubVar, uub.M(i13));
            va2Var.q0.o(R.drawable.msg_media, qf6.L0(2131753078), true);
            va2Var.S.addView(va2Var.q0, sye.o(i3, -2));
            final byte b26 = 10;
            va2Var.q0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b26;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            qqb qqbVar31 = new qqb(context2);
            va2Var.r0 = qqbVar31;
            uub.Q(qqbVar31, wtb.L0(false), qubVar, uub.M(i13));
            va2Var.r0.o(R.drawable.msg_bot, qf6.L0(2131753086), true);
            va2Var.S.addView(va2Var.r0, sye.o(i3, -2));
            final byte b27 = 11;
            va2Var.r0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b27;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
        }
        TLRPC.Chat chat6 = va2Var.x0;
        if (chat6 != null) {
            if (!oe2.N(chat6)) {
                va2Var.S.setVisibility(8);
                va2Var.H.setVisibility(8);
            }
            u1Var.addView(new fia(context2), sye.o(i3, -2));
        } else if (va2Var.D0 != null) {
            va2Var.s0 = new grb(12, va2Var.resourceProvider, context2);
            String L03 = qf6.L0(2131753028);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != i3) {
                valueOf.setSpan(new ua2((byte) 0), indexOf, indexOf + 10, 33);
            }
            va2Var.s0.setText(valueOf);
            u1Var.addView(va2Var.s0, sye.o(i3, -2));
            qqb qqbVar32 = new qqb(context2);
            va2Var.u0 = qqbVar32;
            fg0 L04 = wtb.L0(true);
            qub M = uub.M(i);
            int i14 = wtb.i6;
            uub.Q(qqbVar32, L04, M, uub.M(i14));
            va2Var.u0.o(R.drawable.menu_factcheck, qf6.L0(2131752902), false);
            qqb qqbVar33 = va2Var.u0;
            int i15 = wtb.q6;
            qqbVar33.g(i15, i15);
            u1Var.addView(va2Var.u0, sye.o(i3, -2));
            final byte b28 = 13;
            va2Var.u0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b28;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j5 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j5;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j5));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = x07.j(9, "chatMode");
                            j6.putLong("chat_id", va2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j6));
                            break;
                    }
                }
            });
            grb grbVar2 = new grb(12, va2Var.resourceProvider, context2);
            va2Var.t0 = grbVar2;
            grbVar2.setFixedSize(12);
            u1Var.addView(va2Var.t0, sye.o(i3, -2));
            qqb qqbVar34 = va2Var.u0;
            TLRPC.UserFull userFull2 = va2Var.E0;
            qqbVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            grb grbVar3 = va2Var.t0;
            TLRPC.UserFull userFull3 = va2Var.E0;
            grbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = va2Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                va2Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(va2Var.T, sye.o(i3, -2));
                hj5 hj5Var = new hj5(context2);
                hj5Var.setText(qf6.L0(2131753097));
                va2Var.T.addView(hj5Var, sye.o(i3, -2));
                qqb qqbVar35 = new qqb(context2);
                va2Var.m0 = qqbVar35;
                uub.Q(qqbVar35, wtb.L0(false), qubVar, uub.M(i14));
                va2Var.m0.setPrioritizeTitleOverValue(true);
                va2Var.T.addView(va2Var.m0, sye.o(i3, -2));
                final ju0 g = ju0.g(va2Var.currentAccount);
                final byte b29 = 0;
                va2Var.m0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ka2
                    public final /* synthetic */ va2 b;

                    {
                        this.b = va2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b30 = b29;
                        ju0 ju0Var = g;
                        va2 va2Var4 = this.b;
                        switch (b30) {
                            case 0:
                                long j5 = va2Var4.C0;
                                if (ju0Var.h(j5, false) != null) {
                                    va2Var4.presentFragment(new zt0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = va2Var4.C0;
                                if (ju0Var.h(j6, false) != null) {
                                    va2Var4.presentFragment(new zt0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.m(j3)) {
                    long i16 = g.i(j3);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i16 > 0) {
                        double d = i16 / 1.0E9d;
                        if (d > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) pl.p0((int) d, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                        }
                    }
                    va2Var.m0.s(qf6.L0(2131753095), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new ze6(pl.M(30.0f), va2Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    va2Var.m0.s(qf6.L0(2131753095), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                }
                va2Var.m0.setVisibility(g.b(j3) ? 0 : 8);
                qqb qqbVar36 = new qqb(context2);
                va2Var.n0 = qqbVar36;
                uub.Q(qqbVar36, wtb.L0(false), null, uub.M(i14));
                final byte b30 = 1;
                va2Var.n0.setPrioritizeTitleOverValue(true);
                va2Var.T.addView(va2Var.n0, sye.o(-1, -2));
                va2Var.n0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: ka2
                    public final /* synthetic */ va2 b;

                    {
                        this.b = va2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b302 = b30;
                        ju0 ju0Var = g;
                        va2 va2Var4 = this.b;
                        switch (b302) {
                            case 0:
                                long j5 = va2Var4.C0;
                                if (ju0Var.h(j5, false) != null) {
                                    va2Var4.presentFragment(new zt0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = va2Var4.C0;
                                if (ju0Var.h(j6, false) != null) {
                                    va2Var4.presentFragment(new zt0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    qqb qqbVar37 = va2Var.n0;
                    String L05 = qf6.L0(2131753096);
                    if (g.c(j3).amount <= 0) {
                        b1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        b1 = f5b.b1(false, TextUtils.concat("XTR", f5b.I0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    qqbVar37.s(L05, b1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new ze6(pl.M(30.0f), va2Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    va2Var.n0.s(qf6.L0(2131753096), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                va2Var.n0.setVisibility(g.a(j3) ? 0 : 8);
                grb grbVar4 = new grb(12, va2Var.getResourceProvider(), context2);
                grbVar4.setFixedSize(12);
                num2 = num;
                grbVar4.setTag(R.id.fit_width_tag, num2);
                u1Var.addView(grbVar4, sye.o(-1, 12));
                va2Var.T.setVisibility((va2Var.n0.getVisibility() == 0 || va2Var.m0.getVisibility() == 0) ? 0 : 8);
                chat = va2Var.x0;
                b = 14;
                if ((chat == null && chat.creator) || ((user = va2Var.D0) != null && user.bot && user.bot_can_edit)) {
                    if (chat != null) {
                        j = chat.linked_community_id;
                        j2 = -chat.id;
                    } else {
                        TLRPC.User user3 = va2Var.D0;
                        j = user3.linked_community_id;
                        j2 = user3.id;
                    }
                    final long j5 = j2;
                    final long j6 = j;
                    final boolean z8 = va2Var.D0 != null;
                    if (j6 != 0) {
                        qp2 qp2Var = new qp2(context2, va2Var.resourceProvider);
                        va2Var.h0 = qp2Var;
                        qp2Var.a(va2Var.currentAccount, va2Var.getMessagesController().M0(Long.valueOf(j6)));
                        qp2 qp2Var2 = va2Var.h0;
                        final byte b31 = 0;
                        fg0 L06 = wtb.L0(false);
                        int i17 = wtb.i6;
                        uub.Q(qp2Var2, L06, null, uub.M(i17));
                        va2Var.h0.setOnClickListener(new View.OnClickListener(va2Var) { // from class: la2
                            public final /* synthetic */ va2 b;

                            {
                                this.b = va2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b31) {
                                    case 0:
                                        va2 va2Var4 = this.b;
                                        ah7 messagesController = va2Var4.getMessagesController();
                                        long j7 = j6;
                                        if (!oe2.N(messagesController.M0(Long.valueOf(j7)))) {
                                            va2Var4.showDialog(new oq2(va2Var4, j7, null, null));
                                            break;
                                        } else {
                                            va2Var4.presentFragment(new op2(x07.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new hp2(x07.k(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        u1Var.addView(va2Var.h0, sye.o(-1, -2));
                        qqb qqbVar38 = new qqb(context2);
                        va2Var.j0 = qqbVar38;
                        qqbVar38.o(R.drawable.outline_community_remove_24, qf6.L0(z8 ? 2131751841 : va2Var.J0 ? 2131751840 : 2131751839), false);
                        qqb qqbVar39 = va2Var.j0;
                        int i18 = wtb.p7;
                        qqbVar39.g(i18, i18);
                        uub.Q(va2Var.j0, wtb.L0(false), null, uub.M(i17));
                        qqb qqbVar40 = va2Var.j0;
                        va2Var2 = va2Var;
                        context3 = context;
                        qqbVar40.setOnClickListener(new View.OnClickListener() { // from class: ma2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = qf6.M0(2131751872, null);
                                va2 va2Var4 = va2.this;
                                rj.s0(va2Var4, M0, qf6.M0(z8 ? 2131751874 : va2Var4.J0 ? 2131751873 : 2131751871, null), qf6.M0(2131746035, null), true, new u30(va2Var4, j5, j6, (byte) 2));
                            }
                        });
                        u1Var.addView(va2Var2.j0, sye.o(-1, -2));
                        grb grbVar5 = new grb(12, va2Var2.getResourceProvider(), context3);
                        va2Var2.k0 = grbVar5;
                        grbVar5.setFixedSize(14);
                        va2Var2.k0.setTag(R.id.fit_width_tag, num2);
                        u1Var.addView(va2Var2.k0, sye.o(-1, 14));
                    } else {
                        va2Var2 = va2Var;
                        context3 = context2;
                        qqb qqbVar41 = new qqb(context3);
                        va2Var2.g0 = qqbVar41;
                        qqbVar41.g(wtb.v6, wtb.u6);
                        uub.V(va2Var2.g0.getTextView(), wtb.Zl);
                        uub.Q(va2Var2.g0, wtb.L0(false), null, uub.M(wtb.i6));
                        va2Var2.g0.o(R.drawable.msg_groups, qf6.L0(z8 ? 2131751938 : va2Var2.J0 ? 2131751936 : 2131751933), false);
                        final byte b32 = 1;
                        va2Var2.g0.setOnClickListener(new View.OnClickListener(va2Var2) { // from class: la2
                            public final /* synthetic */ va2 b;

                            {
                                this.b = va2Var2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b32) {
                                    case 0:
                                        va2 va2Var4 = this.b;
                                        ah7 messagesController = va2Var4.getMessagesController();
                                        long j7 = j5;
                                        if (!oe2.N(messagesController.M0(Long.valueOf(j7)))) {
                                            va2Var4.showDialog(new oq2(va2Var4, j7, null, null));
                                            break;
                                        } else {
                                            va2Var4.presentFragment(new op2(x07.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new hp2(x07.k(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        grb grbVar6 = new grb(12, va2Var2.resourceProvider, context3);
                        va2Var2.i0 = grbVar6;
                        grbVar6.setText(qf6.L0(z8 ? 2131751937 : va2Var2.J0 ? 2131751935 : 2131751932));
                        u1Var.addView(va2Var2.g0, sye.o(-1, -2));
                        u1Var.addView(va2Var2.i0, sye.o(-1, -2));
                    }
                } else {
                    va2Var2 = va2Var;
                    context3 = context2;
                }
                chat2 = va2Var2.x0;
                if (chat2 != null && chat2.creator) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    va2Var2.d0 = frameLayout2;
                    u1Var.addView(frameLayout2, sye.o(-1, -2));
                    osb osbVar = new osb(context3);
                    va2Var2.e0 = osbVar;
                    uub.X(osbVar.getTextView(), wtb.p7, null);
                    uub.Q(va2Var2.e0, wtb.L0(false), null, uub.M(wtb.i6));
                    if (va2Var2.D0 == null) {
                        va2Var2.e0.b(qf6.L0(2131751523), false);
                    } else {
                        boolean z9 = va2Var2.J0;
                        osb osbVar2 = va2Var2.e0;
                        if (z9) {
                            osbVar2.b(qf6.L0(2131752388), false);
                        } else {
                            osbVar2.b(qf6.L0(2131751529), false);
                        }
                    }
                    va2Var2.d0.addView(va2Var2.e0, sye.c(-2.0f, -1));
                    va2Var2.e0.setOnClickListener(new View.OnClickListener(va2Var2) { // from class: ja2
                        public final /* synthetic */ va2 b;

                        {
                            this.b = va2Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b42 = b;
                            byte b52 = 4;
                            er5 er5Var = null;
                            va2 va2Var4 = this.b;
                            switch (b42) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", va2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    sh2 sh2Var = new sh2(bundle);
                                    sh2Var.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var);
                                    break;
                                case 1:
                                    sa2 sa2Var = va2Var4.R0;
                                    long j32 = va2Var4.C0;
                                    if (!va2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                                if (chatFull5 != null) {
                                                    TLRPC.Photo photo = chatFull5.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, va2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", va2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    sh2 sh2Var2 = new sh2(bundle2);
                                    sh2Var2.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var2);
                                    break;
                                case 3:
                                    va2Var4.presentFragment(new pv0(va2Var4.w0));
                                    break;
                                case 4:
                                    va2Var4.presentFragment(new ph1(-va2Var4.w0));
                                    break;
                                case 5:
                                    va2Var4.presentFragment(new yg1(va2Var4.x0));
                                    break;
                                case 6:
                                    va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", va2Var4.C0);
                                    va2Var4.presentFragment(new xf1(bundle3));
                                    break;
                                case 8:
                                    va2Var4.presentFragment(new cc(va2Var4.C0));
                                    break;
                                case 9:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                                    break;
                                case 12:
                                    va2Var4.n0();
                                    break;
                                case 13:
                                    va2Var4.i0();
                                    break;
                                case 14:
                                    va2 va2Var5 = this.b;
                                    rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (pl.J1(va2Var4)) {
                                        wg6 wg6Var = new wg6(4);
                                        wg6Var.m0 = -va2Var4.w0;
                                        TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                        if (chatFull6 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                        va2Var4.presentFragment(wg6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = va2Var4.w0;
                                    qqb qqbVar72 = va2Var4.I;
                                    boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                                    kb2 kb2Var = new kb2(null);
                                    kb2Var.N = new ArrayList();
                                    kb2Var.O = new ArrayList();
                                    kb2Var.Q = new ArrayList();
                                    kb2Var.d0 = true;
                                    kb2Var.g0 = new ArrayList();
                                    kb2Var.p0 = new HashMap();
                                    kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                                    kb2Var.t0 = false;
                                    kb2Var.a0 = j42;
                                    kb2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull7 = va2Var4.y0;
                                    kb2Var.Z = chatFull7;
                                    if (chatFull7 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            kb2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            kb2Var.d0(false);
                                        }
                                    }
                                    va2Var4.presentFragment(kb2Var);
                                    break;
                                case 17:
                                    long j52 = va2Var4.w0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.P = false;
                                    dc2Var.Q = false;
                                    dc2Var.F = j52;
                                    TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j52));
                                    dc2Var.f = M02;
                                    dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                                    dc2Var.h = va2Var4.y0;
                                    va2Var4.presentFragment(dc2Var);
                                    break;
                                case 18:
                                    oo8 oo8Var = new oo8(va2Var4.w0);
                                    oo8Var.s = new pa2(va2Var4, b52);
                                    va2Var4.presentFragment(oo8Var);
                                    break;
                                case 19:
                                    va2Var4.f0();
                                    break;
                                case 20:
                                    zf5 zf5Var = new zf5(-va2Var4.x0.id);
                                    zf5Var.c = va2Var4.M0;
                                    zf5Var.m0 = va2Var4;
                                    va2Var4.presentFragment(zf5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", va2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                                    sh2 sh2Var3 = new sh2(bundle4);
                                    sh2Var3.B0(va2Var4.y0);
                                    va2Var4.presentFragment(sh2Var3);
                                    break;
                                case 22:
                                    do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull8 = va2Var4.y0;
                                    do6Var.m0(chatFull8, chatFull8.exported_invite);
                                    va2Var4.presentFragment(do6Var);
                                    break;
                                case 23:
                                    if (!oe2.V(va2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", va2Var4.w0);
                                        ve2 ve2Var = new ve2(bundle5);
                                        TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                        ve2Var.b = chatFull9;
                                        if (chatFull9 != null) {
                                            if (ve2Var.a == null) {
                                                ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                            }
                                            ve2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ve2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ve2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ve2Var.w = (byte) 1;
                                            }
                                        }
                                        va2Var4.presentFragment(ve2Var);
                                        break;
                                    } else {
                                        va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j62 = x07.j(9, "chatMode");
                                    j62.putLong("chat_id", va2Var4.w0);
                                    j62.putLong("welcome_messages_chat_id", va2Var4.w0);
                                    va2Var4.presentFragment(new cw1(j62));
                                    break;
                            }
                        }
                    });
                    u1Var.addView(new fia(context3), sye.o(-1, -2));
                }
                UndoView undoView = new UndoView(context3);
                va2Var2.c = undoView;
                hz0Var.addView(undoView, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                ow3 ow3Var6 = va2Var2.w;
                TLRPC.User user4 = va2Var2.D0;
                ow3Var6.setText(tx3.l(user4 == null ? jx2.p(user4) : va2Var2.x0.title, va2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
                ow3 ow3Var7 = va2Var2.w;
                ow3Var7.setSelection(ow3Var7.p());
                chatFull = va2Var2.y0;
                if (chatFull == null) {
                    va2Var2.F.setText(chatFull.about);
                } else {
                    TLRPC.UserFull userFull4 = va2Var2.E0;
                    if (userFull4 != null) {
                        va2Var2.F.setText(userFull4.about);
                    }
                }
                va2Var2.p0();
                va2Var2.u0(true, false);
                return va2Var2.fragmentView;
            }
        }
        num2 = num;
        chat = va2Var.x0;
        b = 14;
        if (chat == null) {
        }
        va2Var2 = va2Var;
        context3 = context2;
        chat2 = va2Var2.x0;
        if (chat2 != null) {
            FrameLayout frameLayout22 = new FrameLayout(context3);
            va2Var2.d0 = frameLayout22;
            u1Var.addView(frameLayout22, sye.o(-1, -2));
            osb osbVar3 = new osb(context3);
            va2Var2.e0 = osbVar3;
            uub.X(osbVar3.getTextView(), wtb.p7, null);
            uub.Q(va2Var2.e0, wtb.L0(false), null, uub.M(wtb.i6));
            if (va2Var2.D0 == null) {
            }
            va2Var2.d0.addView(va2Var2.e0, sye.c(-2.0f, -1));
            va2Var2.e0.setOnClickListener(new View.OnClickListener(va2Var2) { // from class: ja2
                public final /* synthetic */ va2 b;

                {
                    this.b = va2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b;
                    byte b52 = 4;
                    er5 er5Var = null;
                    va2 va2Var4 = this.b;
                    switch (b42) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", va2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            sh2 sh2Var = new sh2(bundle);
                            sh2Var.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var);
                            break;
                        case 1:
                            sa2 sa2Var = va2Var4.R0;
                            long j32 = va2Var4.C0;
                            if (!va2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : va2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = va2Var4.getMessagesController().M0(Long.valueOf(va2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull5 = va2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.Photo photo = chatFull5.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                er5Var = er5.j(va2Var4.y0.chat_photo.video_sizes.get(0), va2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, va2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, sa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", va2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            sh2 sh2Var2 = new sh2(bundle2);
                            sh2Var2.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var2);
                            break;
                        case 3:
                            va2Var4.presentFragment(new pv0(va2Var4.w0));
                            break;
                        case 4:
                            va2Var4.presentFragment(new ph1(-va2Var4.w0));
                            break;
                        case 5:
                            va2Var4.presentFragment(new yg1(va2Var4.x0));
                            break;
                        case 6:
                            va2Var4.presentFragment(p7b.e0(va2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", va2Var4.C0);
                            va2Var4.presentFragment(new xf1(bundle3));
                            break;
                        case 8:
                            va2Var4.presentFragment(new cc(va2Var4.C0));
                            break;
                        case 9:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-intro");
                            break;
                        case 10:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0) + "-commands");
                            break;
                        case 11:
                            l11.u(view.getContext(), "https://t.me/BotFather?start=" + va2.e0(va2Var4.D0));
                            break;
                        case 12:
                            va2Var4.n0();
                            break;
                        case 13:
                            va2Var4.i0();
                            break;
                        case 14:
                            va2 va2Var5 = this.b;
                            rj.r(va2Var5, false, va2Var5.x0, null, false, true, true, false, new pa2(va2Var5, (byte) 7));
                            break;
                        case 15:
                            if (pl.J1(va2Var4)) {
                                wg6 wg6Var = new wg6(4);
                                wg6Var.m0 = -va2Var4.w0;
                                TLRPC.ChatFull chatFull6 = va2Var4.y0;
                                if (chatFull6 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull6.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        wg6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                wg6Var.M0 = new pa2(va2Var4, (byte) 6);
                                va2Var4.presentFragment(wg6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = va2Var4.w0;
                            qqb qqbVar72 = va2Var4.I;
                            boolean z62 = qqbVar72 != null && qqbVar72.getVisibility() == 0;
                            kb2 kb2Var = new kb2(null);
                            kb2Var.N = new ArrayList();
                            kb2Var.O = new ArrayList();
                            kb2Var.Q = new ArrayList();
                            kb2Var.d0 = true;
                            kb2Var.g0 = new ArrayList();
                            kb2Var.p0 = new HashMap();
                            kb2Var.r0 = new xa2(kb2Var, (byte) 5);
                            kb2Var.t0 = false;
                            kb2Var.a0 = j42;
                            kb2Var.o0 = z62;
                            TLRPC.ChatFull chatFull7 = va2Var4.y0;
                            kb2Var.Z = chatFull7;
                            if (chatFull7 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull7.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    kb2Var.m0 = tL_chatInviteExported;
                                } else {
                                    kb2Var.d0(false);
                                }
                            }
                            va2Var4.presentFragment(kb2Var);
                            break;
                        case 17:
                            long j52 = va2Var4.w0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.P = false;
                            dc2Var.Q = false;
                            dc2Var.F = j52;
                            TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(j52));
                            dc2Var.f = M02;
                            dc2Var.s = oe2.T(M02) && !dc2Var.f.megagroup;
                            dc2Var.h = va2Var4.y0;
                            va2Var4.presentFragment(dc2Var);
                            break;
                        case 18:
                            oo8 oo8Var = new oo8(va2Var4.w0);
                            oo8Var.s = new pa2(va2Var4, b52);
                            va2Var4.presentFragment(oo8Var);
                            break;
                        case 19:
                            va2Var4.f0();
                            break;
                        case 20:
                            zf5 zf5Var = new zf5(-va2Var4.x0.id);
                            zf5Var.c = va2Var4.M0;
                            zf5Var.m0 = va2Var4;
                            va2Var4.presentFragment(zf5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", va2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(va2Var4.J0 || va2Var4.x0.gigagroup) || oe2.Y(va2Var4.x0)) ? 3 : 0);
                            sh2 sh2Var3 = new sh2(bundle4);
                            sh2Var3.B0(va2Var4.y0);
                            va2Var4.presentFragment(sh2Var3);
                            break;
                        case 22:
                            do6 do6Var = new do6(va2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull8 = va2Var4.y0;
                            do6Var.m0(chatFull8, chatFull8.exported_invite);
                            va2Var4.presentFragment(do6Var);
                            break;
                        case 23:
                            if (!oe2.V(va2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", va2Var4.w0);
                                ve2 ve2Var = new ve2(bundle5);
                                TLRPC.ChatFull chatFull9 = va2Var4.y0;
                                ve2Var.b = chatFull9;
                                if (chatFull9 != null) {
                                    if (ve2Var.a == null) {
                                        ve2Var.a = ve2Var.getMessagesController().M0(Long.valueOf(ve2Var.c));
                                    }
                                    ve2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull9.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ve2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ve2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ve2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ve2Var.w = (byte) 1;
                                    }
                                }
                                va2Var4.presentFragment(ve2Var);
                                break;
                            } else {
                                va2Var4.presentFragment(new ia2(va2Var4.w0, va2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j62 = x07.j(9, "chatMode");
                            j62.putLong("chat_id", va2Var4.w0);
                            j62.putLong("welcome_messages_chat_id", va2Var4.w0);
                            va2Var4.presentFragment(new cw1(j62));
                            break;
                    }
                }
            });
            u1Var.addView(new fia(context3), sye.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context3);
        va2Var2.c = undoView2;
        hz0Var.addView(undoView2, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ow3 ow3Var62 = va2Var2.w;
        TLRPC.User user42 = va2Var2.D0;
        ow3Var62.setText(tx3.l(user42 == null ? jx2.p(user42) : va2Var2.x0.title, va2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        ow3 ow3Var72 = va2Var2.w;
        ow3Var72.setSelection(ow3Var72.p());
        chatFull = va2Var2.y0;
        if (chatFull == null) {
        }
        va2Var2.p0();
        va2Var2.u0(true, false);
        return va2Var2.fragmentView;
    }

    @Override // tr5
    public final boolean d() {
        return true;
    }

    public final void d0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().J2.f(-this.w0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            u87 u87Var = (u87) a10.g(1, arrayList);
            str = !TextUtils.isEmpty(u87Var.z) ? u87Var.z.toString() : !TextUtils.isEmpty(u87Var.v) ? u87Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = qf6.M0(2131742433, null);
        }
        this.f0.u(qf6.M0(2131742439, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().n4.y1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // as7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        qqb qqbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = es7.T;
        boolean z2 = true;
        long j = this.C0;
        int i4 = 0;
        if (i == i3) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.w0) {
                if (this.y0 == null && (editTextBoldCursor = this.F) != null) {
                    editTextBoldCursor.setText(chatFull.about);
                }
                boolean z3 = this.y0 == null;
                this.y0 = chatFull;
                d0();
                if (j != 0) {
                    this.G0 = false;
                } else {
                    if (!this.F0) {
                        TLRPC.ChatFull chatFull2 = this.y0;
                    }
                    TLRPC.ChatFull chatFull3 = this.y0;
                    if (chatFull3 == null || chatFull3.linked_chat_id == 0) {
                        z = true;
                        this.G0 = z;
                        qqbVar = this.R;
                        if (qqbVar != null) {
                            qqbVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    qqbVar = this.R;
                    if (qqbVar != null) {
                    }
                }
                if (oe2.T(this.x0) && !this.y0.hidden_prehistory) {
                    z2 = false;
                }
                this.K0 = z2;
                u0(false, false);
                if (z3) {
                    m0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == es7.u5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                qqb qqbVar2 = this.R;
                if (qqbVar2 != null) {
                    qqbVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = ah7.u5;
            if ((intValue & 2) != 0) {
                p0();
            }
            if ((intValue & 1) != 0) {
                w0();
                return;
            }
            return;
        }
        if (i == es7.b1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            so5 so5Var = this.parentLayout;
            if (so5Var == null || so5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == es7.a5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.w0) {
                TLRPC.ChatFull N0 = getMessagesController().N0(longValue2);
                this.y0 = N0;
                if (N0 != null) {
                    this.L0 = N0.available_reactions;
                }
                x0(true);
                return;
            }
            return;
        }
        if (i != es7.D3) {
            if (i == es7.E0) {
                if (((Long) objArr[0]).longValue() == j) {
                    r0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == es7.N3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == es7.y1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    so5 so5Var2 = this.parentLayout;
                    if (so5Var2 == null || so5Var2.getLastFragment() != this) {
                        removeSelfFromStack();
                        return;
                    } else {
                        finishFragment();
                        return;
                    }
                }
                return;
            }
        }
        if (((Long) objArr[0]).longValue() == j) {
            if (this.n0 != null) {
                ju0 g = ju0.g(this.currentAccount);
                this.n0.setVisibility(g.a(j) ? 0 : 8);
                this.n0.w(f5b.b1(false, TextUtils.concat("XTR", f5b.H0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                qqb qqbVar3 = this.l0;
                if (qqbVar3 != null) {
                    qqbVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.T.setVisibility((this.n0.getVisibility() == 0 || this.m0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.m0 != null) {
                ju0 g2 = ju0.g(this.currentAccount);
                this.m0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) pl.p0((int) d, 0));
                    } else {
                        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                        decimalFormatSymbols.setDecimalSeparator('.');
                        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                        decimalFormat.setMinimumFractionDigits(2);
                        decimalFormat.setMaximumFractionDigits(3);
                        decimalFormat.setGroupingUsed(false);
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                    }
                }
                this.m0.w(spannableStringBuilder, true);
                qqb qqbVar4 = this.l0;
                if (qqbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    qqbVar4.setNeedDivider(z2);
                }
                LinearLayout linearLayout = this.T;
                if (this.n0.getVisibility() != 0 && this.m0.getVisibility() != 0) {
                    i4 = 8;
                }
                linearLayout.setVisibility(i4);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        if (this.s.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.s.c && super.dismissDialogOnPause(dialog);
    }

    public final void f0() {
        yi1 yi1Var = new yi1(-this.x0.id);
        yi1Var.m0 = this;
        presentFragment(yi1Var);
        ah7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", ah7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(qd qdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, yh1 yh1Var) {
        qdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        k86 k86Var = new k86(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        k86Var.m1(yh1Var);
        k86Var.l1(tL_premium_boostsStatus, true);
        k86Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            k86Var.H2 = new gz1(this, M0, (byte) 24);
        }
        showDialog(k86Var);
    }

    @Override // tr5
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override // tr5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final y3a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ta2 ta2Var = this.c0;
        int i = wtb.i6;
        arrayList.add(new wub(ta2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.c0, 4, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.u6));
        arrayList.add(new wub(this.c0, 0, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.v6));
        arrayList.add(new wub(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        qqb qqbVar = this.V;
        if (qqbVar != null) {
            arrayList.add(new wub(qqbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        }
        arrayList.add(new wub(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.k6));
        arrayList.add(new wub(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = wtb.d6;
        arrayList.add(new wub(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.e0, 4, new Class[]{osb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        qqb qqbVar2 = this.L;
        if (qqbVar2 != null) {
            arrayList.add(new wub(qqbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        }
        qqb qqbVar3 = this.b0;
        if (qqbVar3 != null) {
            arrayList.add(new wub(qqbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            c41.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? pl.U2(qf6.G(getMessagesController().n4.y1.f(), "ChannelTopicsForbidden", new Object[0])) : pl.U2(qf6.M0(2131752238, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        l54 l54Var = new l54(null);
        l54Var.a = j;
        l54Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        op0 op0Var = new op0(this, view, (byte) 1);
        l54Var.c = z;
        l54Var.d = z2;
        l54Var.e = z3;
        l54Var.h = op0Var;
        presentFragment(l54Var);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = en4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        sl3 sl3Var = new sl3(j);
        sl3Var.setCurrentAccount(i);
        sl3Var.E2 = new of(sl3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(sl3Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        ah7.s1(this.currentAccount).Z2(j, j2, true, false, new ca2(this, (byte) 1));
    }

    public final /* synthetic */ void k0() {
        this.P0 = true;
        es7 f = es7.f(this.currentAccount);
        int i = ah7.u5;
        f.k(2, 2);
    }

    public final /* synthetic */ void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            ah7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new oa2(this, (byte) 2));
        }
        s0(false, true);
        kc0 kc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        kc0Var.n(null, null, this.r, obj);
        this.S0.I(0);
        this.c0.e.d();
    }

    public final void m0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new oa2(this, (byte) 0));
    }

    public final void n0() {
        this.s.n(this.v0 != null, new qa2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.S0.I(0);
        this.S0.L(43);
        this.c0.e.d();
    }

    public final void o0() {
        ow3 ow3Var;
        String str;
        String str2;
        if (this.O0 || (ow3Var = this.w) == null) {
            return;
        }
        if (ow3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            pl.B3(this.w);
            return;
        }
        this.O0 = true;
        byte b = 20;
        String str3 = "";
        if (this.D0 != null) {
            TL_bots.setBotInfo setbotinfo = new TL_bots.setBotInfo();
            setbotinfo.bot = getMessagesController().q1(this.D0);
            byte b2 = 4;
            setbotinfo.flags |= 4;
            setbotinfo.lang_code = "";
            if (!this.D0.first_name.equals(this.w.getText().toString())) {
                setbotinfo.name = this.w.getText().toString();
                setbotinfo.flags |= 8;
            }
            TLRPC.UserFull userFull = this.E0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                setbotinfo.about = this.F.getText().toString();
                setbotinfo.flags |= 1;
            }
            this.b = new qd(3, null, getParentActivity());
            this.b.setOnCancelListener(new fu0(this, getConnectionsManager().sendRequest(setbotinfo, new yl(this, setbotinfo, b)), b2));
            this.b.show();
            return;
        }
        if (!oe2.T(this.x0) && (!this.K0 || this.F0)) {
            getMessagesController().R(getParentActivity(), this.w0, this, new pa2(this, (byte) 5), null);
            return;
        }
        if (this.y0 != null && oe2.T(this.x0)) {
            TLRPC.ChatFull chatFull = this.y0;
            boolean z = chatFull.hidden_prehistory;
            boolean z2 = this.K0;
            if (z != z2) {
                chatFull.hidden_prehistory = z2;
                getMessagesController().q5(this.w0, this.K0);
            }
        }
        if (this.s.g()) {
            this.N0 = true;
            qd qdVar = new qd(3, null, getParentActivity());
            this.b = qdVar;
            qdVar.setOnCancelListener(new bt0(this, (byte) 6));
            this.b.show();
            return;
        }
        if (!this.x0.title.equals(this.w.getText().toString())) {
            getMessagesController().A(this.w0, this.w.getText().toString(), null);
        }
        TLRPC.ChatFull chatFull2 = this.y0;
        if (chatFull2 != null && (str = chatFull2.about) != null) {
            str3 = str;
        }
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
            ah7 messagesController = getMessagesController();
            long j = this.w0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.y0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.j1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new ga5(messagesController, chatFull3, obj, b), 64);
        }
        boolean z3 = this.F0;
        TLRPC.Chat chat = this.x0;
        boolean z4 = chat.forum;
        if (z3 != z4 || this.H0 != chat.forum_tabs || this.I0 != chat.forum_sidebar) {
            boolean z5 = this.H0 != chat.forum_tabs;
            boolean z6 = this.I0 != chat.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().p5(this.w0, this.F0, this.H0, this.I0);
            if (this.F0 && !this.H0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof cw1) && ((cw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.w0);
                        so5 parentLayout = getParentLayout();
                        HashSet hashSet = r5c.s1;
                        ((ActionBarLayout) parentLayout).b(i, r5c.F0(getMessagesController(), getMessagesStorage(), bundle));
                    }
                }
            }
            if (z5 || z6) {
                v0(z5);
            }
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ow3 ow3Var = this.w;
        if (ow3Var == null || !ow3Var.e) {
            return c0(z);
        }
        if (!z) {
            return false;
        }
        ow3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0060, code lost:
    
        if (r1 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0127, code lost:
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().n4.y1.f()) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0131, code lost:
    
        if (r1.linked_chat_id != 0) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015b  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        TLRPC.Chat chat;
        long j = this.w0;
        long j2 = this.C0;
        boolean z = true;
        if (j == 0) {
            TLRPC.User X1 = j2 == 0 ? null : getMessagesController().X1(Long.valueOf(j2));
            this.D0 = X1;
            if (X1 == null) {
                TLRPC.User j0 = pj7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().j4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList M0 = pj7.a0(this.currentAccount).M0(hashSet);
                        if (!M0.isEmpty()) {
                            this.E0 = (TLRPC.UserFull) M0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.x0;
            pc0 pc0Var = this.r;
            if (chat == null) {
            }
            ur5 ur5Var = this.s;
            ur5Var.a = this;
            ur5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, es7.y1);
            getNotificationCenter().b(this, es7.b1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.w0));
        this.x0 = M02;
        if (M02 == null) {
            TLRPC.Chat Q = pj7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().b4(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull F0 = pj7.a0(this.currentAccount).F0(this.w0, oe2.T(this.x0), new CountDownLatch(1), false, false, 0);
                    this.y0 = F0;
                }
            }
            return false;
        }
        chat = this.x0;
        pc0 pc0Var2 = this.r;
        if (chat == null) {
            this.z0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.A0 = TLRPC.TL_chatBannedRights.clone(this.x0.banned_rights);
            this.B0 = TLRPC.TL_chatBannedRights.clone(this.x0.default_banned_rights);
            pc0Var2.j(5L, this.x0.title, null, null);
            this.J0 = oe2.T(this.x0) && !this.x0.megagroup;
            TLRPC.Chat chat2 = this.x0;
            boolean z2 = chat2.forum;
            this.F0 = z2;
            this.H0 = chat2.forum_tabs;
            this.I0 = chat2.forum_sidebar;
            if (j2 == 0) {
                if (!z2) {
                    TLRPC.ChatFull chatFull = this.y0;
                }
                TLRPC.ChatFull chatFull2 = this.y0;
                if (chatFull2 != null) {
                }
                this.G0 = z;
                getNotificationCenter().b(this, es7.T);
                getNotificationCenter().b(this, es7.u5);
                getNotificationCenter().b(this, es7.a5);
                getNotificationCenter().b(this, es7.N3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, es7.T);
            getNotificationCenter().b(this, es7.u5);
            getNotificationCenter().b(this, es7.a5);
            getNotificationCenter().b(this, es7.N3);
        } else {
            pc0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, es7.E0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, es7.D3);
            }
        }
        ur5 ur5Var2 = this.s;
        ur5Var2.a = this;
        ur5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, es7.y1);
        getNotificationCenter().b(this, es7.b1);
        if (this.y0 != null) {
            m0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ur5 ur5Var = this.s;
        if (ur5Var != null) {
            ur5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, es7.T);
            getNotificationCenter().n(this, es7.u5);
            getNotificationCenter().n(this, es7.a5);
            getNotificationCenter().n(this, es7.N3);
        } else {
            getNotificationCenter().n(this, es7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, es7.D3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, es7.y1);
        getNotificationCenter().n(this, es7.b1);
        ow3 ow3Var = this.w;
        if (ow3Var != null) {
            ow3Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ArrayList arrayList = this.Q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((em) obj).n(null);
        }
        ow3 ow3Var = this.w;
        if (ow3Var != null) {
            ow3Var.u();
        }
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.s.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.s.j(i, strArr, iArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ow3 ow3Var = this.w;
        if (ow3Var != null) {
            ow3Var.v();
            this.w.getEditText().requestFocus();
        }
        t0();
        pl.X2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                uub.l(editTextBoldCursor, 30, wtb.G6, null);
            }
            kc0 kc0Var = this.e;
            if (kc0Var != null) {
                kc0Var.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        er5 m;
        if (this.e == null || this.P0) {
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
        TLRPC.User X1 = this.C0 == 0 ? null : getMessagesController().X1(Long.valueOf(this.C0));
        if (M0 == null && X1 == null) {
            return;
        }
        this.D0 = X1;
        this.x0 = M0;
        if (X1 != null) {
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            if (userProfilePhoto != null) {
                fileLocation = userProfilePhoto.photo_small;
                this.v0 = fileLocation;
                m = er5.m(this.currentAccount, 1, X1);
                this.e.g(X1, this.r);
                if (m != null) {
                    z = true;
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        } else {
            TLRPC.ChatPhoto chatPhoto = M0.photo;
            if (chatPhoto != null) {
                TLRPC.FileLocation fileLocation2 = chatPhoto.photo_small;
                X1 = M0;
                fileLocation = fileLocation2;
                this.v0 = fileLocation;
                m = er5.m(this.currentAccount, 1, X1);
                this.e.g(X1, this.r);
                if (m != null) {
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        }
        if (this.c0 != null) {
            if (z || this.s.g()) {
                this.c0.o(R.drawable.msg_addphoto, qf6.M0(2131752170, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, qf6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new l79(R.raw.camera_outline, pl.M(50.0f), pl.M(50.0f), false, null);
            }
            this.c0.e.setTranslationX(-pl.M(8.0f));
            this.c0.e.setAnimation(this.S0);
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().r();
        }
        if (this.a0 != null && getMessagesController().n4.M2.f && oe2.V(this.x0)) {
            this.a0.setVisibility(0);
        }
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        em m;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            this.K0 = !oe2.T(chat) || this.y0.hidden_prehistory;
            this.L0 = this.y0.available_reactions;
            this.Q0.clear();
            ArrayList arrayList = this.Q0;
            TLRPC.Chat chat2 = this.x0;
            TLRPC.ChatFull chatFull2 = this.y0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && oe2.V(chat2)) {
                TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
                if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(ygc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = em.l(ygc.t0, em.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? em.m(ygc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, em.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = iw6.d0(ygc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            em l = em.l(ygc.t0, em.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().n4.M2.f && oe2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        d0();
    }

    public final void r0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        this.E0 = userFull;
        if (userFull != null) {
            if (this.D0 == null) {
                long j = this.C0;
                this.D0 = j == 0 ? null : getMessagesController().X1(Long.valueOf(j));
            }
            qqb qqbVar = this.o0;
            if (qqbVar != null) {
                qqbVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? qf6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            qqb qqbVar2 = this.u0;
            if (qqbVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                qqbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            grb grbVar = this.t0;
            if (grbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                grbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        ur5 ur5Var = this.s;
        if (ur5Var != null) {
            ur5Var.f = bundle.getString("path");
        }
    }

    public final void s0(boolean z, boolean z2) {
        if (this.n == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (!z2) {
            RadialProgressView radialProgressView = this.n;
            if (z) {
                radialProgressView.setAlpha(1.0f);
                this.n.setVisibility(0);
                this.f.setAlpha(1.0f);
                this.f.setVisibility(0);
                return;
            }
            radialProgressView.setAlpha(0.0f);
            this.n.setVisibility(4);
            this.f.setAlpha(0.0f);
            this.f.setVisibility(4);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h = animatorSet2;
        RadialProgressView radialProgressView2 = this.n;
        if (z) {
            radialProgressView2.setVisibility(0);
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            RadialProgressView radialProgressView3 = this.n;
            Property property = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<z81, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<z81, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new y7((byte) 16, (Object) this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        ur5 ur5Var = this.s;
        if (ur5Var != null && (str = ur5Var.f) != null) {
            bundle.putString("path", str);
        }
        ow3 ow3Var = this.w;
        if (ow3Var != null) {
            String obj = ow3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        qqb qqbVar;
        qqb qqbVar2;
        b98 b98Var;
        int v0;
        ArrayList<Integer> arrayList;
        k88 k88Var = this.M;
        if (k88Var != null) {
            TLRPC.Chat chat = this.x0;
            qqb qqbVar3 = this.O;
            boolean z = (qqbVar3 != null && qqbVar3.getVisibility() == 0) || ((qqbVar = this.R) != null && qqbVar.getVisibility() == 0) || ((oe2.n0(this.x0) && oe2.N(this.x0)) || ((qqbVar2 = this.N) != null && qqbVar2.getVisibility() == 0));
            Paint paint = k88Var.n;
            int i = k88Var.a;
            stb stbVar = k88Var.d;
            if (chat != null) {
                k88Var.w = z;
                k88Var.r = new nqb(tx3.m(chat.title, wtb.o2.getFontMetricsInt(), false, null, 0), 13.0f, pl.o());
                b98 b98Var2 = k88Var.x;
                if (b98Var2 != null) {
                    b98Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = b98.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    b98Var = new b98(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    k88Var.x = b98Var;
                } else {
                    if (oe2.I(chat) >= 0) {
                        b98 c = b98.c(i, oe2.I(chat));
                        c.a = pl.M(11.0f);
                        c.d();
                        b98Var = c;
                    } else {
                        b98Var = null;
                    }
                    k88Var.x = b98Var;
                }
                if (b98Var != null) {
                    b98Var.e(k88Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean b = stbVar != null ? stbVar.b() : wtb.I.o();
                    int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    k88Var.r.m(i4);
                    paint.setColor(wtb.p1(0.1f, i4));
                    b98 b98Var3 = new b98(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    b98Var3.a = pl.M(11.0f);
                    b98Var3.d();
                    k88Var.y = b98Var3;
                    b98Var3.e(k88Var);
                    return;
                }
                int F = oe2.F(chat);
                if (F < 7) {
                    int i5 = wtb.r8[F];
                    k88Var.s = i5;
                    v0 = wtb.v0(i5, stbVar);
                } else {
                    rg7 rg7Var = ah7.s1(ygc.t0).H3;
                    qg7 d = rg7Var != null ? rg7Var.d(F) : null;
                    if (d != null) {
                        k88Var.s = -1;
                        v0 = d.f();
                    } else {
                        int i6 = wtb.r8[0];
                        k88Var.s = i6;
                        v0 = wtb.v0(i6, stbVar);
                    }
                }
                k88Var.r.m(v0);
                paint.setColor(wtb.p1(0.1f, v0));
                b98 a = b98.a(i, F);
                a.a = pl.M(11.0f);
                a.d();
                k88Var.y = a;
                a.e(k88Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u0(boolean z, boolean z2) {
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
        TLRPC.ChatFull chatFull;
        String str2;
        int i6;
        String M0;
        qqb qqbVar;
        qqb qqbVar2;
        qqb qqbVar3;
        qqb qqbVar4;
        String str3;
        int i7;
        qqb qqbVar5;
        qqb qqbVar6;
        qqb qqbVar7;
        qqb qqbVar8;
        qqb qqbVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = oe2.t0(this.x0);
        grb grbVar = this.Q;
        if (grbVar != null) {
            grbVar.setVisibility((this.J != null || ((qqbVar7 = this.K) != null && qqbVar7.getVisibility() == 0) || (((qqbVar8 = this.O) != null && qqbVar8.getVisibility() == 0) || ((qqbVar9 = this.I) != null && qqbVar9.getVisibility() == 0))) ? 0 : 8);
        }
        qqb qqbVar10 = this.Z;
        if (qqbVar10 != null) {
            qqbVar10.setVisibility(oe2.T(this.x0) ? 0 : 8);
        }
        qqb qqbVar11 = this.K;
        if (qqbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                qqbVar11.setVisibility(8);
            } else {
                qqbVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(qf6.M0(2131751346, "Discussion"), qf6.M0(2131751338, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = oe2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        qqb qqbVar12 = this.K;
                        if (isEmpty) {
                            qqbVar12.u(qf6.M0(2131751346, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            qqbVar12.u(qf6.M0(2131751346, "Discussion"), a10.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = oe2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        qqb qqbVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = qf6.M0(2131748626, "LinkedChannel");
                            String str4 = M03.title;
                            qqb qqbVar14 = this.R;
                            qqbVar13.u(M04, str4, false, R.drawable.msg_channel, qqbVar14 != null && qqbVar14.getVisibility() == 0);
                        } else {
                            String M05 = qf6.M0(2131748626, "LinkedChannel");
                            String i8 = a10.i("@", K2);
                            qqb qqbVar15 = this.R;
                            qqbVar13.u(M05, i8, false, R.drawable.msg_channel, qqbVar15 != null && qqbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        qqb qqbVar16 = this.I;
        if (qqbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                qqbVar16.setVisibility(8);
            } else {
                qqbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                qqb qqbVar17 = this.I;
                if (z4) {
                    qqbVar17.q(qf6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    qqbVar17.q(qf6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 == null || !(chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                boolean z5 = this.x0.noforwards;
                if (this.J0) {
                    if (t0) {
                        str3 = "TypePublic";
                        i7 = 2131743558;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743559;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743562;
                    }
                    M0 = qf6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743557;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743560;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743561;
                    }
                    M0 = qf6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                qqb qqbVar18 = this.J;
                if (z6) {
                    String M06 = qf6.M0(2131752234, "ChannelType");
                    qqb qqbVar19 = this.O;
                    qqbVar18.u(M06, str5, false, R.drawable.msg_channel, (qqbVar19 != null && qqbVar19.getVisibility() == 0) || ((qqbVar3 = this.K) != null && qqbVar3.getVisibility() == 0) || ((qqbVar4 = this.R) != null && qqbVar4.getVisibility() == 0));
                } else {
                    String M07 = qf6.M0(2131749138, "GroupType");
                    qqb qqbVar20 = this.O;
                    qqbVar18.u(M07, str5, false, R.drawable.msg_groups, (qqbVar20 != null && qqbVar20.getVisibility() == 0) || ((qqbVar = this.K) != null && qqbVar.getVisibility() == 0) || ((qqbVar2 = this.R) != null && qqbVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? qf6.M0(2131743567, "TypeLocationGroupEdit") : String.format(a10.k(new StringBuilder("https://"), getMessagesController().P2, "/%s"), oe2.K(this.x0, false));
                qqb qqbVar21 = this.J;
                String M09 = qf6.M0(2131743568, "TypeLocationGroup");
                qqb qqbVar22 = this.O;
                qqbVar21.u(M09, M08, false, R.drawable.msg_channel, (qqbVar22 != null && qqbVar22.getVisibility() == 0) || ((qqbVar5 = this.K) != null && qqbVar5.getVisibility() == 0) || ((qqbVar6 = this.R) != null && qqbVar6.getVisibility() == 0));
            }
        }
        byte b = 2;
        if (this.O != null) {
            if (!this.K0 || this.F0) {
                str = "ChatHistoryVisible";
                i5 = 2131752185;
            } else {
                str = "ChatHistoryHidden";
                i5 = 2131752189;
            }
            this.O.u(qf6.M0(2131752186, "ChatHistoryShort"), qf6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
            this.O.setEnabled(!this.F0);
            boolean z7 = (this.F0 || t0 || ((chatFull = this.y0) != null && (chatFull.linked_chat_id != 0 || (chatFull.location instanceof TLRPC.TL_channelLocation)))) ? false : true;
            ValueAnimator valueAnimator = this.T0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.O.getAlpha() <= 0.0f && !z7) {
                this.O.setVisibility(8);
                t0();
            } else if (this.O.getVisibility() != 0 || this.O.getAlpha() < 1.0f || !z7) {
                ArrayList arrayList = new ArrayList();
                int i9 = 0;
                boolean z8 = false;
                while (i9 < this.G.getChildCount()) {
                    LinearLayout linearLayout = this.G;
                    if (z8) {
                        arrayList.add(linearLayout.getChildAt(i9));
                    } else if (linearLayout.getChildAt(i9) == this.O) {
                        z8 = true;
                    }
                    i9++;
                    z8 = z8;
                }
                int i10 = 0;
                boolean z9 = false;
                while (i10 < this.x.getChildCount()) {
                    u1 u1Var = this.x;
                    if (z9) {
                        arrayList.add(u1Var.getChildAt(i10));
                    } else if (u1Var.getChildAt(i10) == this.G) {
                        z9 = true;
                    }
                    i10++;
                    z9 = z9;
                }
                if (this.O.getVisibility() != 0) {
                    this.O.setAlpha(0.0f);
                    this.O.setTranslationY((-r5.getHeight()) / 2.0f);
                }
                this.O.setVisibility(0);
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    ((View) arrayList.get(i11)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                }
                qqb qqbVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(qqbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new tk(this, arrayList, (byte) 9));
                    this.T0.addListener(new dx(this, z7, arrayList, b));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(k63.h);
                    this.T0.start();
                } else {
                    qqbVar23.setAlpha(z7 ? 1.0f : 0.0f);
                    this.O.setTranslationY(((-r5.getHeight()) / 2.0f) * (z7 ? 0.0f : 1.0f));
                    this.O.setScaleY(((z7 ? 1.0f : 0.0f) * 0.8f) + 0.2f);
                    this.O.setVisibility(z7 ? 0 : 8);
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        ((View) arrayList.get(i12)).setTranslationY(0.0f);
                    }
                    this.T0 = null;
                }
            }
        }
        if (this.U != null) {
            if (this.y0 != null) {
                qqb qqbVar24 = this.V;
                if (qqbVar24 != null) {
                    if (qqbVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, sye.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || oe2.Y(this.x0)) {
                    boolean T = oe2.T(this.x0);
                    qqb qqbVar25 = this.U;
                    if (T) {
                        CharSequence M010 = qf6.M0(2131752341, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        qqbVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = qf6.M0(2131752341, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        qqbVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (!chat.gigagroup || oe2.Y(chat)) {
                        int i13 = this.F0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = sh2.o0(tL_chatBannedRights) + i14;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.x0.default_banned_rights;
                            if (!tL_chatBannedRights2.pin_messages) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.invite_users) {
                                i2++;
                            }
                            if (this.F0 && !tL_chatBannedRights2.manage_topics) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.change_info) {
                                i2++;
                            }
                            i3 = i13;
                        } else {
                            i2 = i13;
                            i3 = i2;
                        }
                        qqb qqbVar26 = this.Y;
                        String M012 = qf6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        qqbVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        qqb qqbVar27 = this.Y;
                        CharSequence M013 = qf6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        qqb qqbVar28 = this.Z;
                        qqbVar27.u(M013, format, false, R.drawable.msg_user_remove, (qqbVar28 == null || qqbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    qqb qqbVar29 = this.V;
                    if (qqbVar29 != null) {
                        CharSequence M014 = qf6.M0(2131748378, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        qqb qqbVar30 = this.Z;
                        qqbVar29.u(M014, format2, false, R.drawable.msg_requests, (qqbVar30 == null || qqbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    qqb qqbVar31 = this.U;
                    String M015 = qf6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    qqbVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    qqb qqbVar32 = this.Y;
                    CharSequence M016 = qf6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    qqb qqbVar33 = this.Z;
                    qqbVar32.u(M016, format3, false, R.drawable.msg_user_remove, (qqbVar33 == null || qqbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                qqb qqbVar34 = this.X;
                String M017 = qf6.M0(2131752484, "ChannelAdministrators");
                boolean T2 = oe2.T(this.x0);
                TLRPC.ChatFull chatFull7 = this.y0;
                if (T2) {
                    i4 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i4 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
                    int i15 = i;
                    int i16 = i15;
                    while (i15 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.y0.participants.participants.get(i15);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i16++;
                        }
                        i15++;
                    }
                    i4 = i16;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i4);
                qqbVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || oe2.Y(this.x0)) {
                    qqb qqbVar35 = this.U;
                    String M018 = qf6.M0(2131752341, "ChannelMembers");
                    qqb qqbVar36 = this.Z;
                    qqbVar35.o(R.drawable.msg_groups, M018, qqbVar36 != null && qqbVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    qqb qqbVar37 = this.Y;
                    if (z10) {
                        String M019 = qf6.M0(2131752419, null);
                        qqb qqbVar38 = this.Z;
                        qqbVar37.o(R.drawable.msg_chats_remove, M019, qqbVar38 != null && qqbVar38.getVisibility() == 0);
                    } else {
                        qqbVar37.o(R.drawable.msg_permissions, qf6.M0(2131752295, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, qf6.M0(2131752247, "ChannelSubscribers"), true);
                    qqb qqbVar39 = this.Y;
                    String M020 = qf6.M0(2131752419, null);
                    qqb qqbVar40 = this.Z;
                    qqbVar39.o(R.drawable.msg_chats_remove, M020, qqbVar40 != null && qqbVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, qf6.M0(2131752484, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(oe2.w(1, this.x0) ? i : 8);
            x0(z3);
            if (this.y0 == null || !oe2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i17 = this.y0.invitesCount;
                qqb qqbVar41 = this.W;
                if (i17 > 0) {
                    qqbVar41.u(qf6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    qqbVar41.u(qf6.M0(2131748886, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.L != null) {
            y0(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        sl3 sl3Var;
        kk3 kk3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof cw1) {
                    cw1 cw1Var = (cw1) fragmentStack.get(i);
                    if (cw1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(cw1Var, false);
                        cw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, cw1Var)) {
                            es7.e().j(cw1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new r5c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof r5c)) {
                    r5c r5cVar = (r5c) fragmentStack.get(i);
                    if (r5cVar.f() != null && r5cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(r5cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof sl3) && (sl3Var = (sl3) fragmentStack.get(i)) != null && (kk3Var = sl3Var.H3) != null && kk3Var.c()) {
                    sl3Var.H3.a();
                }
                i++;
            }
        }
    }

    public final void w0() {
        if (this.l0 == null) {
            return;
        }
        if (this.D0.usernames.size() <= 1) {
            this.l0.u(qf6.M0(2131752978, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
            return;
        }
        ArrayList<TLRPC.TL_username> arrayList = this.D0.usernames;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.TL_username tL_username = arrayList.get(i2);
            i2++;
            if (tL_username.active) {
                i++;
            }
        }
        this.l0.u(qf6.M0(2131752977, null), qf6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    @Override // tr5
    public final boolean x() {
        return false;
    }

    public final void x0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = oe2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = qf6.M0(2131746093, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(qf6.M0(2131746101, null), str, z, R.drawable.msg_reactions2, true);
            }
            str2 = "1";
        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
            int i2 = 0;
            for (0; i < tL_chatReactionsSome.reactions.size(); i + 1) {
                TLRPC.Reaction reaction = tL_chatReactionsSome.reactions.get(i);
                if (reaction instanceof TLRPC.TL_reactionEmoji) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction).emoticon);
                    if (tL_availableReaction != null) {
                        if (tL_availableReaction.inactive) {
                        }
                        i2++;
                    }
                } else {
                    i = reaction instanceof TLRPC.TL_reactionCustomEmoji ? 0 : i + 1;
                    i2++;
                }
            }
            if (V) {
                if (N0 != null && N0.paid_reactions_available) {
                    i2++;
                }
                str2 = i2 == 0 ? qf6.M0(2131746093, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? qf6.M0(2131746093, null) : qf6.a0(null, null, 2131746098, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = qf6.M0(2131746100, null);
        }
        str = str2;
        this.P.u(qf6.M0(2131746101, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void y0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(qf6.M0(2131746810, null), qf6.M0(2131746800, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(qf6.M0(2131746810, null), f5b.b1(false, qf6.a0(null, null, 2131746784, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // tr5
    public final void U() {
    }
}
