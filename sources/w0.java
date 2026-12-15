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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, bb7 bb7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = bb7Var;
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
                ((zmc) obj).a(Integer.valueOf(i2));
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
                    iic iicVar = h64Var.r;
                    if (iicVar != null) {
                        iicVar.A = i2;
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
                ((se5) obj).h1.x(i2, true);
                break;
            case 10:
                se5 se5Var = (se5) ((rh5) obj).d;
                se5Var.z0(i2);
                se5Var.dismiss();
                break;
            case 11:
                zp6 zp6Var = (zp6) obj;
                if (!zp6Var.c.r() && !zp6Var.c.I) {
                    int o0 = zp6Var.o0(i2);
                    if (zp6Var.c.getCurrentPosition() == o0) {
                        Object d0 = zp6Var.d0();
                        if (d0 instanceof yp6) {
                            ((yp6) d0).w();
                            break;
                        }
                    } else {
                        zp6Var.v0(o0, true);
                        zp6Var.c.E(o0);
                        break;
                    }
                }
                break;
            case 12:
                ((xs6) obj).S.j1(i2 + 8);
                break;
            case 13:
                tkb tkbVar = (tkb) obj;
                boolean contains = tkbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = tkbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    tkbVar.e.remove(Integer.valueOf(i2));
                }
                bm.e0(tkbVar.b, new mb7(tkbVar, (byte) 3));
                break;
            case 14:
                ((nt7) obj).z1(i2);
                break;
            case 15:
                l38 l38Var = (l38) obj;
                if (l38Var.e.getAdapter() instanceof j44) {
                    p54 p54Var = ((j44) l38Var.e.getAdapter()).c;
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
                l38Var.e.x(i2, false);
                break;
            case 16:
                ng8 ng8Var = (ng8) obj;
                o8 o8Var = ng8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    ng8Var.L.d(true);
                }
                if (i2 == 0) {
                    dk.J(ng8Var.getParentActivity(), ng8Var.I.a(), new jg8(ng8Var, (byte) 4));
                    break;
                } else {
                    ng8Var.b0(ng8Var.b, ng8Var.c, true, 0);
                    ng8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                ai8 ai8Var = (ai8) obj;
                o8 o8Var2 = ai8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    ai8Var.n0.d(true);
                }
                if (i2 == 0) {
                    dk.J(ai8Var.getParentActivity(), ai8Var.V.a(), new th8(ai8Var, b2));
                    break;
                } else {
                    ai8Var.k0(0, true);
                    break;
                }
                break;
            case 18:
                bb7 bb7Var = (bb7) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    bm.f3(new he7((Object) rga.B(i2), bb7.B0(bb7Var.k), bb7Var.f1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((vw8) obj).b.x(i2, true);
                break;
            case 20:
                suc sucVar = (suc) obj;
                if (sucVar.V == null && view.getAlpha() != 0.0f) {
                    sucVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i2 == 0) {
                    xy8 xy8Var = profileActivity.O;
                    if (!xy8Var.F1) {
                        if (rsa.x0(xy8Var.getClosestTab())) {
                            xy8 xy8Var2 = profileActivity.O;
                            profileActivity.O.Y0(xy8Var2.x1(xy8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().l5()) {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            xlb D = xlb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new wy8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new st8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (rsa.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    xy8 xy8Var3 = profileActivity.O;
                    int x1 = xy8Var3.x1(xy8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    v71 v71Var = profileActivity.D5;
                    if (v71Var != null) {
                        v71Var.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<bb7> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        he7 he7Var = new he7((Object) profileActivity, a, x1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        m41.b0(profileActivity).K(R.raw.chats_archived, bm.V2(ii6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), ii6.M0(2131743443, null), he7Var).j();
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
                    SparseArray<bb7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                        ug7 ug7Var = new ug7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? m41.b0(profileActivity).L(R.raw.contact_check, ii6.G(i, "StorySavedTitle", new Object[0]), ii6.M0(2131744041, null), ii6.M0(2131743443, null), ug7Var).j() : m41.b0(profileActivity).J(R.raw.chats_archived, ii6.G(i, "StoryArchived", new Object[0]), ii6.M0(2131743443, null), 5000, false, ug7Var).j()).w = new fl8((Object) profileActivity, (Object) zArr3, (byte) 26);
                        break;
                    }
                }
                break;
            case 22:
                u89 u89Var = ((g89) obj).h;
                bc5 bc5Var = u89Var.d;
                ArrayList arrayList4 = u89Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    u89Var.w = true;
                    u89Var.h.a(i2, true);
                    int i7 = ((e89) arrayList4.get(i2)).d;
                    int K0 = bc5Var.K0();
                    if ((bc5Var.m(i7) != null || Math.abs(i7 - K0) <= u89Var.r * 9) && hoa.c()) {
                        y79 y79Var = new y79(u89Var.getContext());
                        y79Var.a = ((e89) arrayList4.get(i2)).d;
                        bc5Var.v0(y79Var);
                        break;
                    } else {
                        u89Var.c.H0();
                        l27 l27Var = u89Var.f;
                        l27Var.b = K0 < i7 ? 0 : 1;
                        l27Var.d(i7, 0, false, false);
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
                ((up9) obj).Q.f4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.q0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                x0b x0bVar = ((y0b) obj).a2;
                int i9 = x0b.w;
                x0bVar.a(i2);
                break;
            case 27:
                ((x0b) obj).a(i2);
                break;
            default:
                tbb tbbVar = (tbb) obj;
                tbbVar.i0.E(i2);
                tbbVar.q0(i2, true);
                break;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
