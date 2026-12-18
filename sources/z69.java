// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z69 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public z69(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, wd] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // d6
    public final void b(int i) {
        long j;
        int i2;
        ?? r6;
        int i3;
        int i4;
        String str;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        hya hyaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                s59 s59Var = profileActivity.R;
                if (s59Var == null || (hyaVar = s59Var.z0) == null || !hyaVar.s0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.X3();
                    return;
                }
            }
            if (i == 2) {
                profileActivity.j3(false);
                return;
            }
            final byte b = 1;
            if (i == 1) {
                TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X1.id);
                bundle.putBoolean("addContact", true);
                yx2 yx2Var = new yx2(bundle, profileActivity.D0);
                yx2Var.S = new p59(profileActivity, X1);
                profileActivity.presentFragment(yx2Var);
                return;
            }
            if (i == 3) {
                Bundle k = nk4.k(3, "onlySelect", "dialogsType", true);
                k.putString("selectAlertString", on6.M0(2131745228, null));
                k.putString("selectAlertStringGroup", on6.M0(2131745229, null));
                bp3 bp3Var = new bp3(k);
                bp3Var.H2 = profileActivity;
                profileActivity.presentFragment(bp3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new yx2(bundle2, profileActivity.D0));
                return;
            }
            byte b2 = 16;
            if (i == 5) {
                TLRPC.User X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
                if (X12 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                String M0 = on6.M0(2131751511, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131754088, null);
                alertDialog$Builder.j(on6.M0(2131751557, null), new kk8(this, X12, b2));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                profileActivity.showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, profileActivity.D0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.d3(false);
                return;
            }
            if (i == 45) {
                profileActivity.d3(true);
                return;
            }
            byte b3 = 8;
            byte b4 = 24;
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new m09(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                f6c f6cVar = profileActivity.D0;
                pr8 pr8Var = new pr8(this, b4);
                Pattern pattern = ek.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    jz0 i12 = le9.i(1, null, context, false);
                    wy0 wy0Var = i12.z0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    ei9 ei9Var = new ei9(context);
                    linearLayout.addView(ei9Var, zdf.t(v18.u1, v18.u1, 17, 0, 21, 0, 11));
                    ei9Var.f(R.raw.raised_hand, v18.u1, v18.u1, null);
                    ei9Var.setAutoRepeat(false);
                    ei9Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(cm.o());
                    textView2.setGravity(17);
                    textView2.setText(on6.M0(2131751381, null));
                    textView2.setTextSize(1, 20.0f);
                    int i13 = j6c.A6;
                    m7c.X(textView2, i13, f6cVar);
                    linearLayout.addView(textView2, zdf.t(-1, -2, 17, 20, 0, 20, 14));
                    n09 n09Var = new n09(context, f6cVar);
                    n09Var.a.l(on6.M0(2131751380, null), false);
                    n09Var.b.setText(on6.M0(2131751377, null));
                    n09Var.d.setVisibility(8);
                    ImageView imageView = n09Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    m7c.s(imageView, i13, f6cVar, mode);
                    linearLayout.addView(n09Var, zdf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    n09 n09Var2 = new n09(context, f6cVar);
                    n09Var2.a.l(on6.M0(2131751379, null), false);
                    n09Var2.b.setText(on6.M0(2131751376, null));
                    n09Var2.d.setVisibility(8);
                    ImageView imageView2 = n09Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    m7c.s(imageView2, i13, f6cVar, mode);
                    linearLayout.addView(n09Var2, zdf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    n09 n09Var3 = new n09(context, f6cVar);
                    n09Var3.a.l(on6.M0(2131751378, null), false);
                    n09Var3.b.setText(on6.M0(2131751375, null));
                    n09Var3.d.setVisibility(8);
                    ImageView imageView3 = n09Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    m7c.s(imageView3, i13, f6cVar, mode);
                    linearLayout.addView(n09Var3, zdf.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    f71 f71Var = new f71(f6cVar, context, true);
                    f71Var.setOnClickListener(new s(zArr, wy0Var, (byte) 16));
                    f71Var.f();
                    f71Var.i(on6.M0(2131751382, null), false, true);
                    linearLayout.addView(f71Var, zdf.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    i12.Q = linearLayout;
                    i12.show();
                    i12.m(new fi2(zArr, pr8Var, (byte) 24));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().s5(profileActivity.h1, 0, false, new es2(profileActivity, r9, b));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = on6.J0(1, "DeleteTopics");
                ee eeVar2 = alertDialog$Builder2.a;
                eeVar2.V = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic f = ep7.s1(i10).m4.f(profileActivity.i1, profileActivity.j1);
                final byte b5 = 0;
                eeVar2.X = on6.a0("DeleteSelectedTopic", null, 2131751457, f == null ? "topic" : f.title);
                alertDialog$Builder2.j(on6.M0(2131751557, null), new wd(this) { // from class: x69
                    public final /* synthetic */ z69 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // wd
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void p(ee eeVar3, int i14) {
                        aw5 aw5Var;
                        aw5 aw5Var2;
                        aw5 aw5Var3;
                        aw5 aw5Var4;
                        int i15;
                        int i16;
                        boolean z;
                        no7 no7Var;
                        TLRPC.Photo photo;
                        byte b6 = b5;
                        z69 z69Var = this.b;
                        switch (b6) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = z69Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                profileActivity2.getMessagesController().m4.d(arrayList, profileActivity2.i1);
                                profileActivity2.M1 = (byte) 0;
                                aw5Var = ((e) profileActivity2).parentLayout;
                                if (aw5Var != null) {
                                    aw5Var2 = ((e) profileActivity2).parentLayout;
                                    if (aw5Var2.getFragmentStack() != null) {
                                        for (int i17 = 0; i17 < aw5Var3.getFragmentStack().size(); i17++) {
                                            aw5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) aw5Var4.getFragmentStack().get(i17);
                                            if ((eVar instanceof zw1) && ((zw1) eVar).c() == profileActivity2.j1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new d51(p31.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, on6.J0(1, "TopicsDeleted")).j();
                                }
                                eeVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = z69Var.b;
                                i15 = ((e) profileActivity3).currentAccount;
                                if (ep7.s1(i15).x2()) {
                                    i16 = ((e) profileActivity3).currentAccount;
                                    i5.b(i16);
                                    break;
                                } else {
                                    profileActivity3.m1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.h1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = z69Var.b;
                                int realPosition = profileActivity4.r0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                TLRPC.UserFull userFull = profileActivity4.z2;
                                if (profileActivity4.M2 == null || realPosition != 0) {
                                    if (profileActivity4.y5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                        userFull.fallback_photo = null;
                                        userFull.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().p2(userFull, true);
                                        profileActivity4.w4(false);
                                    }
                                    if (profileActivity4.r0.getRealCount() == 1) {
                                        profileActivity4.L3(true);
                                    }
                                    if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize x = kj4.x(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize x2 = kj4.x(F2.sizes, 1000, false, null, false);
                                            if (x != null && x2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = x.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = x2.location;
                                            }
                                        } else {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                        }
                                        profileActivity4.getMessagesController().j0(null);
                                    } else {
                                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                        tL_inputPhoto.id = F.id;
                                        tL_inputPhoto.access_hash = F.access_hash;
                                        byte[] bArr = F.file_reference;
                                        tL_inputPhoto.file_reference = bArr;
                                        if (bArr == null) {
                                            tL_inputPhoto.file_reference = new byte[0];
                                        }
                                        profileActivity4.getMessagesController().j0(tL_inputPhoto);
                                        sr7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new xp7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                    }
                                    e69 e69Var = profileActivity4.r0;
                                    ArrayList arrayList2 = e69Var.b1;
                                    ArrayList arrayList3 = e69Var.Z0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (no7Var = e69Var.W0) == null) {
                                            arrayList3.remove(realPosition);
                                            e69Var.Y0.remove(realPosition);
                                            e69Var.X0.remove(realPosition);
                                            e69Var.a1.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            e69Var.c1.remove(realPosition);
                                            e69Var.d1.remove(realPosition);
                                            e69Var.e1.remove(realPosition);
                                            e69Var.h1.delete(realPosition);
                                            e69Var.f1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                e69Var.T0 = (qy5) arrayList2.get(0);
                                                e69Var.U0 = null;
                                                e69Var.V0 = null;
                                            }
                                            e69Var.H0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            no7Var.e(photo2.id);
                                            z = true;
                                        }
                                    }
                                    if (z || profileActivity4.r0.getRealCount() <= 0) {
                                        profileActivity4.r0.setVisibility(8);
                                        profileActivity4.i0.setForegroundAlpha(1.0f);
                                        profileActivity4.b0.setVisibility(0);
                                        profileActivity4.L0 = true;
                                        View m = profileActivity4.c.m(0);
                                        if (m != null) {
                                            profileActivity4.a.C0(0, m.getTop() - profileActivity4.v2(), i83.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.u0.a();
                                    if (profileActivity4.K6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.K6, true);
                                    }
                                    profileActivity4.s2 = (cm.R1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || cm.D1()) ? false : true;
                                    profileActivity4.M2 = null;
                                    profileActivity4.N2 = null;
                                    e69 e69Var2 = profileActivity4.r0;
                                    e69Var2.L0 = true;
                                    e69Var2.O0 = profileActivity4.O2;
                                    e69Var2.u1 = null;
                                    e69Var2.v1 = null;
                                    e69Var2.setCreateThumbFromParent(false);
                                    profileActivity4.w4(true);
                                    profileActivity4.U3(false, true);
                                    v18 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i18 = ep7.z5;
                                    notificationCenter.k(2, Integer.valueOf(ep7.z5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(on6.M0(2131752564, null), new ce8((byte) 16));
                eeVar2.show();
                TextView textView3 = (TextView) eeVar2.d(-1);
                if (textView3 != null) {
                    m7c.X(textView3, j6c.k7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                or9.A0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.t1) {
                    profileActivity.presentFragment(qgc.m0(profileActivity.i1, profileActivity.j1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j2 = profileActivity.i1;
                if (j2 != 0) {
                    bundle3.putLong("chat_id", j2);
                } else if (profileActivity.v2) {
                    bundle3.putLong("user_id", profileActivity.h1);
                }
                ic2 ic2Var = new ic2(bundle3);
                TLRPC.ChatFull chatFull = profileActivity.y2;
                if (chatFull != null) {
                    ic2Var.x0(chatFull);
                } else {
                    ic2Var.y0(profileActivity.z2);
                }
                profileActivity.presentFragment(ic2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1));
                if (X13 != null) {
                    Bundle k2 = nk4.k(2, "onlySelect", "dialogsType", true);
                    k2.putBoolean("resetDelegate", false);
                    k2.putBoolean("closeFragment", false);
                    bp3 bp3Var2 = new bp3(k2);
                    bp3Var2.H2 = new xj8((Object) this, (Object) X13, (Object) bp3Var2, (byte) 3);
                    profileActivity.presentFragment(bp3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.o3();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.H2 != null) {
                        j = gl3.E(r0.id);
                    } else {
                        j = profileActivity.h1;
                        if (j == 0) {
                            long j3 = profileActivity.i1;
                            if (j3 == 0) {
                                return;
                            } else {
                                j = -j3;
                            }
                        }
                    }
                    l47 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = l47.X1;
                    mediaDataController.z0(j, 0, null);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            }
            if (i == 15) {
                i2 = 16;
            } else {
                if (i != 16) {
                    if (i == 17) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("chat_id", profileActivity.i1);
                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle4.putBoolean("open_search", true);
                        mj2 mj2Var = new mj2(bundle4);
                        mj2Var.J0(profileActivity.y2);
                        profileActivity.presentFragment(mj2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.r3();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(njb.l0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.i1)), false));
                        return;
                    }
                    if (i == 22) {
                        profileActivity.u3();
                        return;
                    }
                    if (i == 38) {
                        profileActivity.l3();
                        return;
                    }
                    if (i == 48) {
                        ffd ffdVar = new ffd(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1)));
                        ffdVar.j0 = true;
                        profileActivity.presentFragment(ffdVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle j4 = le9.j(2, TeXSymbolParser.TYPE_ATTR);
                        j4.putLong("dialog_id", -profileActivity.i1);
                        uy6 uy6Var = new uy6(j4, null);
                        uy6Var.c = profileActivity.y2;
                        profileActivity.presentFragment(uy6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        String M02 = on6.M0(2131754063, null);
                        ee eeVar3 = alertDialog$Builder3.a;
                        eeVar3.V = M02;
                        eeVar3.X = on6.M0(2131754064, null);
                        alertDialog$Builder3.j(on6.M0(2131744439, null), new wd(this) { // from class: x69
                            public final /* synthetic */ z69 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // wd
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void p(ee eeVar32, int i14) {
                                aw5 aw5Var;
                                aw5 aw5Var2;
                                aw5 aw5Var3;
                                aw5 aw5Var4;
                                int i15;
                                int i16;
                                boolean z;
                                no7 no7Var;
                                TLRPC.Photo photo;
                                byte b6 = b;
                                z69 z69Var = this.b;
                                switch (b6) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = z69Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                        profileActivity2.getMessagesController().m4.d(arrayList, profileActivity2.i1);
                                        profileActivity2.M1 = (byte) 0;
                                        aw5Var = ((e) profileActivity2).parentLayout;
                                        if (aw5Var != null) {
                                            aw5Var2 = ((e) profileActivity2).parentLayout;
                                            if (aw5Var2.getFragmentStack() != null) {
                                                for (int i17 = 0; i17 < aw5Var3.getFragmentStack().size(); i17++) {
                                                    aw5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) aw5Var4.getFragmentStack().get(i17);
                                                    if ((eVar instanceof zw1) && ((zw1) eVar).c() == profileActivity2.j1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new d51(p31.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, on6.J0(1, "TopicsDeleted")).j();
                                        }
                                        eeVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = z69Var.b;
                                        i15 = ((e) profileActivity3).currentAccount;
                                        if (ep7.s1(i15).x2()) {
                                            i16 = ((e) profileActivity3).currentAccount;
                                            i5.b(i16);
                                            break;
                                        } else {
                                            profileActivity3.m1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.h1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = z69Var.b;
                                        int realPosition = profileActivity4.r0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                        TLRPC.UserFull userFull = profileActivity4.z2;
                                        if (profileActivity4.M2 == null || realPosition != 0) {
                                            if (profileActivity4.y5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                userFull.fallback_photo = null;
                                                userFull.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().p2(userFull, true);
                                                profileActivity4.w4(false);
                                            }
                                            if (profileActivity4.r0.getRealCount() == 1) {
                                                profileActivity4.L3(true);
                                            }
                                            if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize x = kj4.x(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize x2 = kj4.x(F2.sizes, 1000, false, null, false);
                                                    if (x != null && x2 != null) {
                                                        profileActivity4.getUserConfig().f().photo.photo_small = x.location;
                                                        profileActivity4.getUserConfig().f().photo.photo_big = x2.location;
                                                    }
                                                } else {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                }
                                                profileActivity4.getMessagesController().j0(null);
                                            } else {
                                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                tL_inputPhoto.id = F.id;
                                                tL_inputPhoto.access_hash = F.access_hash;
                                                byte[] bArr = F.file_reference;
                                                tL_inputPhoto.file_reference = bArr;
                                                if (bArr == null) {
                                                    tL_inputPhoto.file_reference = new byte[0];
                                                }
                                                profileActivity4.getMessagesController().j0(tL_inputPhoto);
                                                sr7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.b(new xp7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                            }
                                            e69 e69Var = profileActivity4.r0;
                                            ArrayList arrayList2 = e69Var.b1;
                                            ArrayList arrayList3 = e69Var.Z0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (no7Var = e69Var.W0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    e69Var.Y0.remove(realPosition);
                                                    e69Var.X0.remove(realPosition);
                                                    e69Var.a1.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    e69Var.c1.remove(realPosition);
                                                    e69Var.d1.remove(realPosition);
                                                    e69Var.e1.remove(realPosition);
                                                    e69Var.h1.delete(realPosition);
                                                    e69Var.f1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        e69Var.T0 = (qy5) arrayList2.get(0);
                                                        e69Var.U0 = null;
                                                        e69Var.V0 = null;
                                                    }
                                                    e69Var.H0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    no7Var.e(photo2.id);
                                                    z = true;
                                                }
                                            }
                                            if (z || profileActivity4.r0.getRealCount() <= 0) {
                                                profileActivity4.r0.setVisibility(8);
                                                profileActivity4.i0.setForegroundAlpha(1.0f);
                                                profileActivity4.b0.setVisibility(0);
                                                profileActivity4.L0 = true;
                                                View m = profileActivity4.c.m(0);
                                                if (m != null) {
                                                    profileActivity4.a.C0(0, m.getTop() - profileActivity4.v2(), i83.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.u0.a();
                                            if (profileActivity4.K6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.K6, true);
                                            }
                                            profileActivity4.s2 = (cm.R1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || cm.D1()) ? false : true;
                                            profileActivity4.M2 = null;
                                            profileActivity4.N2 = null;
                                            e69 e69Var2 = profileActivity4.r0;
                                            e69Var2.L0 = true;
                                            e69Var2.O0 = profileActivity4.O2;
                                            e69Var2.u1 = null;
                                            e69Var2.v1 = null;
                                            e69Var2.setCreateThumbFromParent(false);
                                            profileActivity4.w4(true);
                                            profileActivity4.U3(false, true);
                                            v18 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i18 = ep7.z5;
                                            notificationCenter.k(2, Integer.valueOf(ep7.z5));
                                            profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(on6.M0(2131752564, null), null);
                        profileActivity.showDialog(eeVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        tv0.l(i9, profileActivity.h1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || g31.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            e69 e69Var = profileActivity.r0;
                            qy5 D = e69Var.D(e69Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                kj4.H(i8);
                                File L = kj4.L(D.f, z ? "mp4" : null, true, true);
                                if (z && !L.exists()) {
                                    L = new File(kj4.A(0), kj4.s("mp4", D.f));
                                }
                                if (L.exists()) {
                                    MediaController.b0(L.toString(), profileActivity.getParentActivity(), 0, null, null, new va((byte) 5, this, z));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i == 30) {
                        profileActivity.presentFragment(new UserInfoActivity());
                        return;
                    }
                    if (i == 40) {
                        qj8 qj8Var = new qj8();
                        qj8Var.L = profileActivity;
                        profileActivity.presentFragment(qj8Var);
                        return;
                    }
                    if (i == 42) {
                        if (cm.g(profileActivity.getMessagesController().S2 + "/" + muc.p(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1))))) {
                            d51.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new ch1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new xt6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (ep7.s1(i3).x2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.r0.getRealPosition();
                            qy5 D2 = profileActivity.r0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                kj4.H(i4);
                                Drawable[] drawableArr = PhotoViewer.i9;
                                File L2 = kj4.L(D2.f, PhotoViewer.n0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    qy5 G = profileActivity.r0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    kj4.H(i5);
                                    str = kj4.L(G == null ? null : G.f, PhotoViewer.n0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.u0.p(L2.getAbsolutePath(), str, r9);
                                return;
                            }
                            return;
                        }
                        if (i != 35) {
                            if (i == 36) {
                                profileActivity.q3();
                                return;
                            }
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        e69 e69Var2 = profileActivity.r0;
                        qy5 D3 = e69Var2.D(e69Var2.getRealPosition());
                        if (D3 != null) {
                            byte b6 = D3.p;
                            ee eeVar4 = alertDialog$Builder4.a;
                            if (b6 == 2) {
                                r6 = 0;
                                eeVar4.V = on6.M0(2131754068, null);
                                eeVar4.X = on6.M0(2131754070, null);
                            } else {
                                r6 = 0;
                                eeVar4.V = on6.M0(2131754079, null);
                                eeVar4.X = on6.M0(2131754081, null);
                            }
                            final byte b7 = 2;
                            alertDialog$Builder4.j(on6.M0(2131751557, r6), new wd(this) { // from class: x69
                                public final /* synthetic */ z69 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // wd
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void p(ee eeVar32, int i14) {
                                    aw5 aw5Var;
                                    aw5 aw5Var2;
                                    aw5 aw5Var3;
                                    aw5 aw5Var4;
                                    int i15;
                                    int i16;
                                    boolean z2;
                                    no7 no7Var;
                                    TLRPC.Photo photo;
                                    byte b62 = b7;
                                    z69 z69Var = this.b;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = z69Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                            profileActivity2.getMessagesController().m4.d(arrayList, profileActivity2.i1);
                                            profileActivity2.M1 = (byte) 0;
                                            aw5Var = ((e) profileActivity2).parentLayout;
                                            if (aw5Var != null) {
                                                aw5Var2 = ((e) profileActivity2).parentLayout;
                                                if (aw5Var2.getFragmentStack() != null) {
                                                    for (int i17 = 0; i17 < aw5Var3.getFragmentStack().size(); i17++) {
                                                        aw5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) aw5Var4.getFragmentStack().get(i17);
                                                        if ((eVar instanceof zw1) && ((zw1) eVar).c() == profileActivity2.j1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new d51(p31.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, on6.J0(1, "TopicsDeleted")).j();
                                            }
                                            eeVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = z69Var.b;
                                            i15 = ((e) profileActivity3).currentAccount;
                                            if (ep7.s1(i15).x2()) {
                                                i16 = ((e) profileActivity3).currentAccount;
                                                i5.b(i16);
                                                break;
                                            } else {
                                                profileActivity3.m1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.h1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = z69Var.b;
                                            int realPosition2 = profileActivity4.r0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.r0.F(realPosition2);
                                            TLRPC.UserFull userFull = profileActivity4.z2;
                                            if (profileActivity4.M2 == null || realPosition2 != 0) {
                                                if (profileActivity4.y5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                    userFull.fallback_photo = null;
                                                    userFull.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().p2(userFull, true);
                                                    profileActivity4.w4(false);
                                                }
                                                if (profileActivity4.r0.getRealCount() == 1) {
                                                    profileActivity4.L3(true);
                                                }
                                                if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize x = kj4.x(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize x2 = kj4.x(F2.sizes, 1000, false, null, false);
                                                        if (x != null && x2 != null) {
                                                            profileActivity4.getUserConfig().f().photo.photo_small = x.location;
                                                            profileActivity4.getUserConfig().f().photo.photo_big = x2.location;
                                                        }
                                                    } else {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                    }
                                                    profileActivity4.getMessagesController().j0(null);
                                                } else {
                                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                    tL_inputPhoto.id = F.id;
                                                    tL_inputPhoto.access_hash = F.access_hash;
                                                    byte[] bArr = F.file_reference;
                                                    tL_inputPhoto.file_reference = bArr;
                                                    if (bArr == null) {
                                                        tL_inputPhoto.file_reference = new byte[0];
                                                    }
                                                    profileActivity4.getMessagesController().j0(tL_inputPhoto);
                                                    sr7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.b(new xp7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                                }
                                                e69 e69Var3 = profileActivity4.r0;
                                                ArrayList arrayList2 = e69Var3.b1;
                                                ArrayList arrayList3 = e69Var3.Z0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (no7Var = e69Var3.W0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        e69Var3.Y0.remove(realPosition2);
                                                        e69Var3.X0.remove(realPosition2);
                                                        e69Var3.a1.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        e69Var3.c1.remove(realPosition2);
                                                        e69Var3.d1.remove(realPosition2);
                                                        e69Var3.e1.remove(realPosition2);
                                                        e69Var3.h1.delete(realPosition2);
                                                        e69Var3.f1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            e69Var3.T0 = (qy5) arrayList2.get(0);
                                                            e69Var3.U0 = null;
                                                            e69Var3.V0 = null;
                                                        }
                                                        e69Var3.H0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        no7Var.e(photo2.id);
                                                        z2 = true;
                                                    }
                                                }
                                                if (z2 || profileActivity4.r0.getRealCount() <= 0) {
                                                    profileActivity4.r0.setVisibility(8);
                                                    profileActivity4.i0.setForegroundAlpha(1.0f);
                                                    profileActivity4.b0.setVisibility(0);
                                                    profileActivity4.L0 = true;
                                                    View m = profileActivity4.c.m(0);
                                                    if (m != null) {
                                                        profileActivity4.a.C0(0, m.getTop() - profileActivity4.v2(), i83.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.u0.a();
                                                if (profileActivity4.K6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.K6, true);
                                                }
                                                profileActivity4.s2 = (cm.R1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || cm.D1()) ? false : true;
                                                profileActivity4.M2 = null;
                                                profileActivity4.N2 = null;
                                                e69 e69Var22 = profileActivity4.r0;
                                                e69Var22.L0 = true;
                                                e69Var22.O0 = profileActivity4.O2;
                                                e69Var22.u1 = null;
                                                e69Var22.v1 = null;
                                                e69Var22.setCreateThumbFromParent(false);
                                                profileActivity4.w4(true);
                                                profileActivity4.U3(false, true);
                                                v18 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i18 = ep7.z5;
                                                notificationCenter.k(2, Integer.valueOf(ep7.z5));
                                                profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(on6.M0(2131752564, r6), r6);
                            profileActivity.showDialog(eeVar4);
                            TextView textView4 = (TextView) eeVar4.d(-1);
                            if (textView4 != null) {
                                m7c.X(textView4, j6c.k7, profileActivity.D0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.r0.getRealPosition();
                    TLRPC.Photo F = profileActivity.r0.F(realPosition2);
                    if (F != null) {
                        e69 e69Var3 = profileActivity.r0;
                        ArrayList arrayList = e69Var3.f1;
                        ArrayList arrayList2 = e69Var3.e1;
                        ArrayList arrayList3 = e69Var3.d1;
                        ArrayList arrayList4 = e69Var3.c1;
                        ArrayList arrayList5 = e69Var3.a1;
                        ArrayList arrayList6 = e69Var3.Y0;
                        ArrayList arrayList7 = e69Var3.b1;
                        ArrayList arrayList8 = e69Var3.Z0;
                        no7 no7Var = e69Var3.W0;
                        if (no7Var != null) {
                            no7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            e69Var3.g1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = e69Var3.X0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            qy5 qy5Var = (qy5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, qy5Var);
                            qy5 qy5Var2 = (qy5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, qy5Var2);
                            qy5 qy5Var3 = (qy5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, qy5Var3);
                            rwc rwcVar = (rwc) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, rwcVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f2 = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f2);
                            e69Var3.T0 = (qy5) arrayList7.get(0);
                        }
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = F.id;
                        tL_inputPhoto.access_hash = F.access_hash;
                        tL_inputPhoto.file_reference = F.file_reference;
                        ztc userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new nh8(this, userConfig, F, b3));
                        profileActivity.P.m(profileActivity.h1, F.video_sizes.isEmpty() ? null : 1, 22);
                        TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize x = kj4.x(F.sizes, 800, false, null, false);
                        if (X14 != null) {
                            TLRPC.PhotoSize x2 = kj4.x(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = X14.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = x2.location;
                            userProfilePhoto.photo_big = x.location;
                            userConfig.v(X14);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            v18.f(i7).k(v18.l0, new Object[0]);
                            profileActivity.w4(true);
                        }
                        e69 e69Var4 = profileActivity.r0;
                        e69Var4.H0.g();
                        e69Var4.L();
                        return;
                    }
                    return;
                }
                i2 = 16;
            }
            profileActivity.k3(i == i2);
        }
    }
}
