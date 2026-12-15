// default package

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, db7 db7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = db7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.a;
        byte b2 = 2;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((cnc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((m) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((dj2) view).c(z, true);
                break;
            case 3:
                ((gw1) obj).i8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.W1;
                b32 b32Var = ((ChatAttachAlertPhotoLayout) obj).d;
                b32Var.g2.getActionBarMenuOnItemClick().b(i2);
                b32Var.h2.w(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                h64 h64Var = (h64) obj;
                if (h64Var.n != null && i2 != h64Var.s) {
                    kic kicVar = h64Var.r;
                    if (kicVar != null) {
                        kicVar.A = i2;
                    }
                    h64Var.b(i2, true);
                    h64Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((rc4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                vd4 vd4Var = (vd4) obj;
                td4 td4Var = vd4Var.L;
                if (td4Var != null && i2 < td4Var.l.size()) {
                    ((pd4) vd4Var.L.l.get(i2)).getClass();
                    ((pd4) vd4Var.L.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((ue5) obj).h1.x(i2, true);
                break;
            case 10:
                ue5 ue5Var = (ue5) ((th5) obj).d;
                ue5Var.z0(i2);
                ue5Var.dismiss();
                break;
            case 11:
                bq6 bq6Var = (bq6) obj;
                if (!bq6Var.c.r() && !bq6Var.c.I) {
                    int o0 = bq6Var.o0(i2);
                    if (bq6Var.c.getCurrentPosition() == o0) {
                        Object d0 = bq6Var.d0();
                        if (d0 instanceof aq6) {
                            ((aq6) d0).w();
                            break;
                        }
                    } else {
                        bq6Var.v0(o0, true);
                        bq6Var.c.E(o0);
                        break;
                    }
                }
                break;
            case 12:
                ((zs6) obj).S.j1(i2 + 8);
                break;
            case 13:
                vkb vkbVar = (vkb) obj;
                boolean contains = vkbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = vkbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    vkbVar.e.remove(Integer.valueOf(i2));
                }
                bm.e0(vkbVar.b, new ob7(vkbVar, (byte) 3));
                break;
            case 14:
                ((pt7) obj).z1(i2);
                break;
            case 15:
                n38 n38Var = (n38) obj;
                if (n38Var.e.getAdapter() instanceof j44) {
                    p54 p54Var = ((j44) n38Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !p54Var.x1) {
                        if (i2 == 0 && p54Var.w1) {
                            p54Var.P(true, true, false);
                            break;
                        }
                    } else {
                        p54Var.P(true, false, i2 == 1);
                        break;
                    }
                }
                n38Var.e.x(i2, false);
                break;
            case 16:
                pg8 pg8Var = (pg8) obj;
                o8 o8Var = pg8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    pg8Var.L.d(true);
                }
                if (i2 == 0) {
                    dk.J(pg8Var.getParentActivity(), pg8Var.I.a(), new lg8(pg8Var, (byte) 4));
                    break;
                } else {
                    pg8Var.b0(pg8Var.b, pg8Var.c, true, 0);
                    pg8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                ci8 ci8Var = (ci8) obj;
                o8 o8Var2 = ci8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    ci8Var.n0.d(true);
                }
                if (i2 == 0) {
                    dk.J(ci8Var.getParentActivity(), ci8Var.V.a(), new vh8(ci8Var, b2));
                    break;
                } else {
                    ci8Var.k0(0, true);
                    break;
                }
                break;
            case 18:
                db7 db7Var = (db7) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    bm.f3(new je7((Object) tga.B(i2), db7.B0(db7Var.k), db7Var.f1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((xw8) obj).b.x(i2, true);
                break;
            case 20:
                uuc uucVar = (uuc) obj;
                if (uucVar.V == null && view.getAlpha() != 0.0f) {
                    uucVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i2 == 0) {
                    zy8 zy8Var = profileActivity.O;
                    if (!zy8Var.F1) {
                        if (tsa.x0(zy8Var.getClosestTab())) {
                            zy8 zy8Var2 = profileActivity.O;
                            profileActivity.O.Y0(zy8Var2.x1(zy8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().l5()) {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            zlb D = zlb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new yy8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new ut8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (tsa.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    zy8 zy8Var3 = profileActivity.O;
                    int x1 = zy8Var3.x1(zy8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    v71 v71Var = profileActivity.D5;
                    if (v71Var != null) {
                        v71Var.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<db7> actionModeSelected = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i4).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.O.F(false);
                    if (!arrayList2.isEmpty()) {
                        je7 je7Var = new je7((Object) profileActivity, a, x1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        m41.b0(profileActivity).K(R.raw.chats_archived, bm.V2(ki6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), ki6.M0(2131743443, null), je7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    v71 v71Var2 = profileActivity.D5;
                    if (v71Var2 != null) {
                        v71Var2.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<db7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        i = 0;
                        for (int i5 = 0; i5 < actionModeSelected2.size(); i5++) {
                            TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i5).l;
                            if (storyItem2 != null) {
                                arrayList3.add(storyItem2);
                                i++;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    profileActivity.O.F(false);
                    if (z3) {
                        profileActivity.O.j1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i6);
                            zArr2[i6] = storyItem3.pinned;
                            storyItem3.pinned = z3;
                        }
                        profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.D5 = new v71((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        wg7 wg7Var = new wg7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? m41.b0(profileActivity).L(R.raw.contact_check, ki6.G(i, "StorySavedTitle", new Object[0]), ki6.M0(2131744041, null), ki6.M0(2131743443, null), wg7Var).j() : m41.b0(profileActivity).J(R.raw.chats_archived, ki6.G(i, "StoryArchived", new Object[0]), ki6.M0(2131743443, null), 5000, false, wg7Var).j()).w = new hl8((Object) profileActivity, (Object) zArr3, (byte) 26);
                        break;
                    }
                }
                break;
            case 22:
                w89 w89Var = ((i89) obj).h;
                dc5 dc5Var = w89Var.d;
                ArrayList arrayList4 = w89Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    w89Var.w = true;
                    w89Var.h.a(i2, true);
                    int i7 = ((g89) arrayList4.get(i2)).d;
                    int K0 = dc5Var.K0();
                    if ((dc5Var.m(i7) != null || Math.abs(i7 - K0) <= w89Var.r * 9) && joa.c()) {
                        a89 a89Var = new a89(w89Var.getContext());
                        a89Var.a = ((g89) arrayList4.get(i2)).d;
                        dc5Var.v0(a89Var);
                        break;
                    } else {
                        w89Var.c.H0();
                        n27 n27Var = w89Var.f;
                        n27Var.b = K0 < i7 ? 0 : 1;
                        n27Var.d(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                rj rjVar = (rj) obj;
                EditTextBoldCursor editTextBoldCursor = rjVar.i1;
                bm.w1(editTextBoldCursor);
                rjVar.j1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                rjVar.dismiss();
                break;
            case 24:
                ((wp9) obj).Q.f4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.q0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                z0b z0bVar = ((a1b) obj).a2;
                int i9 = z0b.w;
                z0bVar.a(i2);
                break;
            case 27:
                ((z0b) obj).a(i2);
                break;
            default:
                vbb vbbVar = (vbb) obj;
                vbbVar.i0.E(i2);
                vbbVar.q0(i2, true);
                break;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
