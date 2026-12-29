// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wa3 extends ma {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wa3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        switch (this.d) {
            case 0:
                ta3 ta3Var = (ta3) ((ya3) this.e).n3.get(ci9Var.b());
                int i = ta3Var.a;
                if (i != 5) {
                    if (i != 2 || ta3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = ci9Var.f;
                if (i2 == 2 || i2 == 0) {
                    break;
                }
            case 2:
                int i3 = ci9Var.f;
                if (i3 != 1 && i3 != 2 && i3 != 4) {
                    break;
                }
                break;
            case 3:
                int i4 = ci9Var.f;
                if (i4 != 4 && i4 != 3 && i4 != 5) {
                    break;
                }
                break;
            case 4:
                break;
            default:
                int i5 = ci9Var.f;
                if (i5 != 1 && i5 != 2 && i5 != 4 && i5 != 6) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // gh9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ya3) obj).n3.size();
            case 1:
                return ((nt) obj).h.size();
            case 2:
                return ((w71) obj).c.size();
            case 3:
                return ((of6) obj).s.size();
            case 4:
                return ((ne9) obj).d.size();
            default:
                return ((SaveToGallerySettingsActivity) obj).s.size();
        }
    }

    @Override // gh9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ta3) ((ya3) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((nt) obj).h;
                if (i < 0 || i >= arrayList.size()) {
                    return 0;
                }
                return ((mt) arrayList.get(i)).a;
            case 2:
                return ((v71) ((w71) obj).c.get(i)).a;
            case 3:
                ArrayList arrayList2 = ((of6) obj).s;
                if (i < 0 || i >= arrayList2.size()) {
                    return 2;
                }
                return ((if6) arrayList2.get(i)).a;
            case 4:
                return ((ee9) ((ne9) obj).d.get(i)).a;
            default:
                return ((d3a) ((SaveToGallerySettingsActivity) obj).s.get(i)).a;
        }
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        float f;
        CharSequence charSequence;
        Boolean bool = null;
        String str = null;
        bool = null;
        int i2 = 0;
        i2 = 0;
        switch (this.d) {
            case 0:
                ya3 ya3Var = (ya3) this.e;
                ArrayList arrayList = ya3Var.n3;
                int b = ci9Var.b();
                View view = ci9Var.a;
                ta3 ta3Var = (ta3) arrayList.get(b);
                int i3 = ci9Var.f;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    if (i3 != 5) {
                                        if (i3 == 6) {
                                            ((za3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((pie) view).k(ta3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((bm5) view).setText(ta3Var.f);
                                    break;
                                }
                            } else {
                                ((fje) view).setText(ta3Var.f);
                                break;
                            }
                        } else {
                            ra3 ra3Var = (ra3) view;
                            int i4 = ta3Var.d;
                            int i5 = ta3Var.e;
                            int i6 = ta3Var.c;
                            CharSequence charSequence2 = ta3Var.f;
                            String str2 = ta3Var.g;
                            int i7 = i + 1;
                            boolean z2 = i7 < b() && ((ta3) arrayList.get(i7)).a == i3;
                            ImageView imageView = ra3Var.a;
                            if (i6 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = yle.I.o();
                                xc7 xc7Var = new xc7((byte) 1);
                                xc7Var.b(i4, i5);
                                xc7Var.b = o;
                                imageView.setBackground(xc7Var);
                                imageView.setImageResource(i6);
                            }
                            ra3Var.b.setText(charSequence2);
                            ra3Var.d.setText(str2);
                            ra3Var.e = z2;
                            ra3Var.setWillNotDraw(!z2);
                            int i8 = ta3Var.h;
                            if (i8 >= 0) {
                                xa3[] xa3VarArr = ya3Var.r3;
                                if (i8 >= xa3VarArr.length || xa3VarArr[i8].c > 0) {
                                    bool = Boolean.valueOf(ya3Var.t3[i8]);
                                }
                            }
                            ImageView imageView2 = ra3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(i63.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((ab3) view).a.setText(ta3Var.f);
                        break;
                    }
                } else {
                    t71 t71Var = (t71) view;
                    if (ya3Var.r3 != null) {
                        t71Var.e(ya3Var.u3, ya3Var.i3, ya3Var.s3);
                    }
                    ya3Var.i3 = false;
                    break;
                }
                break;
            case 1:
                if (i >= 0 && i < ((nt) this.e).h.size()) {
                    mt mtVar = (mt) ((nt) this.e).h.get(i);
                    int i9 = i + 1;
                    boolean z3 = i9 < ((nt) this.e).h.size() && ((mt) ((nt) this.e).h.get(i9)).a == mtVar.a;
                    int i10 = ci9Var.f;
                    if (i10 != 0) {
                        if (i10 != 2) {
                            if (i10 == 1) {
                                tie tieVar = (tie) ci9Var.a;
                                byte b2 = mtVar.d;
                                if (b2 == 1) {
                                    z = ((nt) this.e).d.keep_archived_unmuted;
                                    tieVar.setCheckBoxIcon(0);
                                } else if (b2 == 4) {
                                    z = ((nt) this.e).d.keep_archived_folders;
                                    tieVar.setCheckBoxIcon(0);
                                } else if (b2 == 7) {
                                    nt ntVar = (nt) this.e;
                                    boolean z4 = ntVar.d.archive_and_mute_new_noncontact_peers;
                                    if (!ntVar.getUserConfig().p() && !((nt) this.e).getMessagesController().r4.d1.f) {
                                        i2 = R.drawable.permission_locked;
                                    }
                                    tieVar.setCheckBoxIcon(i2);
                                    z = z4;
                                }
                                tieVar.f(mtVar.c, z, z3);
                                break;
                            }
                        } else {
                            fje fjeVar = (fje) ci9Var.a;
                            if (!TextUtils.isEmpty(mtVar.c)) {
                                fjeVar.setFixedSize(0);
                                fjeVar.setText(mtVar.c);
                                break;
                            } else {
                                fjeVar.setFixedSize(12);
                                fjeVar.setText(null);
                                break;
                            }
                        }
                    } else {
                        ((bm5) ci9Var.a).setText(mtVar.c);
                        break;
                    }
                }
                break;
            case 2:
                w71 w71Var = (w71) this.e;
                ArrayList arrayList2 = w71Var.c;
                if (((v71) arrayList2.get(i)).a == 2) {
                    q9f q9fVar = (q9f) ci9Var.a;
                    o71 o71Var = ((v71) arrayList2.get(i)).c;
                    TLObject f2 = w71Var.getMessagesController().f2(o71Var.a);
                    if (f2 instanceof k2d) {
                        k2d k2dVar = (k2d) f2;
                        str = k2dVar.self ? fj6.M0(2131745430, null) : jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                    } else if (f2 instanceof bxb) {
                        str = ((bxb) f2).title;
                    }
                    q9fVar.setSelfAsSavedMessages(true);
                    q9fVar.e(f2, str, q71.f(o71Var.b), i == arrayList2.size() - 1 || ((v71) arrayList2.get(i + 1)).a == 2);
                    break;
                }
                break;
            case 3:
                ArrayList arrayList3 = ((of6) this.e).s;
                if (i >= 0 && i < arrayList3.size()) {
                    if6 if6Var = (if6) arrayList3.get(i);
                    int i11 = ci9Var.f;
                    View view2 = ci9Var.a;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3 && i11 != 4) {
                                    if (i11 == 5) {
                                        pie pieVar = (pie) view2;
                                        if (if6Var.f) {
                                            pieVar.l(if6Var.c, mk7.g1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i12 = i + 1;
                                    boolean z5 = i12 < arrayList3.size() && ((if6) arrayList3.get(i12)).a != 2;
                                    nf6 nf6Var = (nf6) view2;
                                    Switch r2 = nf6Var.f;
                                    ImageView imageView3 = nf6Var.e;
                                    vo voVar = nf6Var.d;
                                    ImageView imageView4 = nf6Var.a;
                                    yb ybVar = nf6Var.c;
                                    int i13 = if6Var.a;
                                    String str3 = if6Var.c;
                                    int i14 = if6Var.e;
                                    ki2 ki2Var = nf6Var.h;
                                    if (i13 == 3) {
                                        ki2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(if6Var.d);
                                        ybVar.setText(str3);
                                        boolean z6 = Integer.bitCount(i14) > 1;
                                        nf6Var.w = z6;
                                        if (z6) {
                                            nf6Var.c(if6Var, false);
                                            voVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            voVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        ybVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(tuh.e(i14), false);
                                        nf6Var.r = Integer.bitCount(i14) > 1;
                                    } else {
                                        ki2Var.setVisibility(0);
                                        ki2Var.a(tuh.e(i14), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        voVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        ybVar.setText(str3);
                                        ybVar.setTranslationX(nm.M(41.0f) * (fj6.a0 ? -2.2f : 1.0f));
                                        nf6Var.w = false;
                                        nf6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nf6Var.b.getLayoutParams();
                                    if (if6Var.a == 3) {
                                        f = (fj6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = nm.M(f);
                                    nf6Var.n = z5;
                                    nf6Var.setWillNotDraw((z5 || nf6Var.r) ? false : true);
                                    nf6Var.b(tuh.f(), false);
                                    break;
                                }
                            } else {
                                fje fjeVar2 = (fje) view2;
                                String str4 = if6Var.c;
                                if (TextUtils.isEmpty(str4)) {
                                    fjeVar2.setFixedSize(12);
                                } else {
                                    fjeVar2.setFixedSize(0);
                                }
                                fjeVar2.setText(str4);
                                fjeVar2.setContentDescription(str4);
                                fjeVar2.setBackground(null);
                                break;
                            }
                        } else {
                            ((mf6) view2).a();
                            break;
                        }
                    } else {
                        ((bm5) view2).setText(if6Var.c);
                        break;
                    }
                }
                break;
            case 4:
                int i15 = ci9Var.f;
                if (i15 == 0 || i15 == 3) {
                    le9 le9Var = (le9) ci9Var.a;
                    le9Var.setScaleX(1.0f);
                    le9Var.setScaleY(1.0f);
                    le9Var.d(i, ((ee9) ((ne9) this.e).d.get(i)).c);
                    break;
                }
            default:
                View view3 = ci9Var.a;
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.e;
                ArrayList arrayList4 = saveToGallerySettingsActivity.s;
                if (((d3a) arrayList4.get(i)).a != 1) {
                    if (((d3a) arrayList4.get(i)).a != 6) {
                        if (((d3a) arrayList4.get(i)).a != 7) {
                            if (((d3a) arrayList4.get(i)).a != 5) {
                                if (((d3a) arrayList4.get(i)).a == 2) {
                                    q9f q9fVar2 = (q9f) view3;
                                    f3a f3aVar = ((d3a) arrayList4.get(i)).c;
                                    Object f22 = saveToGallerySettingsActivity.getMessagesController().f2(f3aVar.d);
                                    if (f22 instanceof k2d) {
                                        k2d k2dVar2 = (k2d) f22;
                                        charSequence = k2dVar2.self ? fj6.M0(2131745430, null) : jx2.m(0, k2dVar2.first_name, k2dVar2.last_name);
                                    } else {
                                        charSequence = f22 instanceof bxb ? ((bxb) f22).title : null;
                                    }
                                    q9fVar2.setSelfAsSavedMessages(true);
                                    StringBuilder sb = new StringBuilder();
                                    if (f3aVar.a()) {
                                        if (f3aVar.a) {
                                            sb.append(fj6.M0(2131745449, null));
                                        }
                                        if (f3aVar.b) {
                                            if (sb.length() != 0) {
                                                sb.append(", ");
                                            }
                                            long j = f3aVar.c;
                                            if (j <= 0 || j >= 4194304000L) {
                                                sb.append(fj6.a0("SaveToGalleryVideos", null, 2131745442, new Object[0]));
                                            } else {
                                                sb.append(fj6.a0("SaveToGalleryVideosUpTo", null, 2131745441, nm.j0(j, true, false)));
                                            }
                                        }
                                    } else {
                                        sb.append(fj6.M0(2131745450, null));
                                    }
                                    q9fVar2.e(f22, charSequence, sb, i == arrayList4.size() - 1 || ((d3a) arrayList4.get(i + 1)).a == 2);
                                    break;
                                }
                            } else {
                                ((bm5) view3).setText(((d3a) arrayList4.get(i)).d);
                                break;
                            }
                        } else {
                            fje fjeVar3 = (fje) view3;
                            if (i != saveToGallerySettingsActivity.h) {
                                fjeVar3.setText(((d3a) arrayList4.get(i)).d);
                                break;
                            } else {
                                long j2 = saveToGallerySettingsActivity.k0().c;
                                if (saveToGallerySettingsActivity.c == null) {
                                    int i16 = saveToGallerySettingsActivity.a;
                                    if (i16 != 1) {
                                        if (i16 != 4) {
                                            if (i16 == 2) {
                                                fjeVar3.setText(fj6.a0("SaveToGalleryVideoHintGroup", null, 2131745444, new Object[0]));
                                                break;
                                            }
                                        } else {
                                            fjeVar3.setText(fj6.a0("SaveToGalleryVideoHintChannels", null, 2131745446, new Object[0]));
                                            break;
                                        }
                                    } else {
                                        fjeVar3.setText(fj6.a0("SaveToGalleryVideoHintUser", null, 2131745443, new Object[0]));
                                        break;
                                    }
                                } else {
                                    fjeVar3.setText(fj6.a0("SaveToGalleryVideoHintCurrent", null, 2131745445, new Object[0]));
                                    break;
                                }
                            }
                        }
                    } else {
                        tie tieVar2 = (tie) view3;
                        g3a k0 = saveToGallerySettingsActivity.k0();
                        if (i != saveToGallerySettingsActivity.e) {
                            tieVar2.f(fj6.M0(2131745442, null), k0.b, false);
                            int i17 = yle.Rj;
                            tieVar2.c(saveToGallerySettingsActivity.getThemedColor(i17), R.drawable.msg_filled_data_videos);
                            saveToGallerySettingsActivity.j0(tieVar2, i17);
                            break;
                        } else {
                            tieVar2.f(fj6.M0(2131745449, null), k0.a, true);
                            int i18 = yle.Uj;
                            tieVar2.c(saveToGallerySettingsActivity.getThemedColor(i18), R.drawable.msg_filled_data_photos);
                            saveToGallerySettingsActivity.j0(tieVar2, i18);
                            break;
                        }
                    }
                } else {
                    ((pie) view3).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
                    break;
                }
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        int i2;
        View view3;
        View view4;
        View view5;
        int i3;
        int i4;
        TLObject O0;
        int i5;
        View view6;
        byte b = this.d;
        View view7 = null;
        Object obj = this.e;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                ya3 ya3Var = (ya3) obj;
                ule uleVar = ya3Var.r2;
                if (i == 0) {
                    Context context = ya3Var.getContext();
                    int[] iArr = bb3.s;
                    va3 va3Var = new va3(this, context, iArr.length, iArr, bb3.w);
                    ya3Var.y3 = va3Var;
                    va3Var.setInterceptTouch(false);
                    View view8 = ya3Var.y3;
                    view8.setTag(-33024);
                    view = view8;
                } else if (i == 1) {
                    Context context2 = ya3Var.getContext();
                    ab3 ab3Var = new ab3(context2);
                    TextView textView = new TextView(context2);
                    ab3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    ane.X(textView, yle.s6, null);
                    ab3Var.addView(textView, euh.d(-1, -2.0f, ex7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ab3Var.setTag(-33024);
                    view = ab3Var;
                } else if (i == 3) {
                    view = new fje(ya3Var.getContext());
                } else if (i == 4) {
                    View bm5Var = new bm5(ya3Var.getContext());
                    ane.h(yle.X5, uleVar, bm5Var);
                    view = bm5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        za3 za3Var = new za3(ya3Var.getContext());
                        za3Var.a = new Path();
                        Paint paint = new Paint(1);
                        za3Var.b = paint;
                        za3Var.c = true;
                        paint.setShadowLayer(nm.M(1.0f), 0.0f, nm.M(-0.66f), 251658240);
                        paint.setColor(yle.v0(null, yle.X5, false));
                        view = za3Var;
                    } else if (i != 7) {
                        view = new ra3(ya3Var.z3, ya3Var.getContext());
                    } else {
                        View h82Var = new h82(ya3Var.getContext(), b4);
                        int i6 = yle.X5;
                        int i7 = ya3.A3;
                        ane.h(i6, ya3Var.r2, h82Var);
                        view = h82Var;
                    }
                } else {
                    pie pieVar = new pie(ya3Var.getContext());
                    ane.W(pieVar.getTextView(), yle.j7, uleVar);
                    ane.h(yle.X5, uleVar, pieVar);
                    view = pieVar;
                }
                return new mg9(view);
            case 1:
                nt ntVar = (nt) obj;
                return new mg9(i == 0 ? new bm5(ntVar.getParentActivity()) : i == 1 ? new tie(ntVar.getParentActivity()) : new fje(ntVar.getParentActivity()));
            case 2:
                if (i == 1) {
                    pie pieVar2 = new pie(viewGroup.getContext());
                    pieVar2.o(R.drawable.msg_contact_add, fj6.M0(2131747455, null), true);
                    pieVar2.g(yle.p6, yle.o6);
                    ane.h(yle.X5, null, pieVar2);
                    view3 = pieVar2;
                } else {
                    if (i == 2) {
                        View q9fVar = new q9f(4, 0, null, viewGroup.getContext(), false, false);
                        ane.h(yle.X5, null, q9fVar);
                        view2 = q9fVar;
                        i2 = -2;
                        return zt6.i(view2, view2, -1, i2);
                    }
                    if (i == 3) {
                        view3 = new tma(viewGroup.getContext(), (y69) null);
                    } else {
                        if (i != 4) {
                            i2 = -2;
                            view2 = null;
                            return zt6.i(view2, view2, -1, i2);
                        }
                        pie pieVar3 = new pie(viewGroup.getContext());
                        pieVar3.k(fj6.M0(2131747447, null), false);
                        pieVar3.g(-1, yle.j7);
                        ane.h(yle.X5, null, pieVar3);
                        view3 = pieVar3;
                    }
                }
                view2 = view3;
                i2 = -2;
                return zt6.i(view2, view2, -1, i2);
            case 3:
                of6 of6Var = (of6) obj;
                Context context3 = viewGroup.getContext();
                return new mg9(i == 0 ? new bm5(context3) : i == 1 ? new mf6(of6Var, context3) : i == 2 ? new hf6(context3) : (i == 3 || i == 4) ? new nf6(of6Var, context3) : i == 5 ? new pie(23, null, context3, false, true) : null);
            case 4:
                ne9 ne9Var = (ne9) obj;
                if (i == 1) {
                    ne9Var.V = new FrameLayout(ne9Var.getContext());
                    iv8 iv8Var = new iv8(0, null, ne9Var.getContext());
                    ne9Var.y0 = iv8Var;
                    int v0 = yle.v0(null, yle.z8, false);
                    int i8 = yle.b5;
                    iv8Var.setColor(so2.f(0.7f, v0, yle.v0(null, i8, false)));
                    ane.s(ne9Var.y0, i8, null, PorterDuff.Mode.MULTIPLY);
                    ne9Var.y0.setScaleX(0.0f);
                    ne9Var.y0.setScaleY(0.0f);
                    ne9Var.y0.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
                    ne9Var.V.addView(ne9Var.y0, euh.e(26, 26, 17));
                    ne9Var.y0.setOnClickListener(new View.OnClickListener(this) { // from class: de9
                        public final /* synthetic */ wa3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view9) {
                            byte b5 = b2;
                            wa3 wa3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view9.getLocationOnScreen(new int[2]);
                                    ne9 ne9Var2 = (ne9) wa3Var.e;
                                    view9.getMeasuredWidth();
                                    view9.getMeasuredHeight();
                                    new dv8(ne9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((ne9) wa3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view4 = ne9Var.V;
                } else if (i != 2) {
                    view4 = new le9(ne9Var, ne9Var.getContext());
                } else {
                    ne9Var.W = new p8a(ne9Var, ne9Var.getContext());
                    g73 g73Var = new g73(ne9Var, ne9Var.getContext());
                    ne9Var.z0 = g73Var;
                    g73Var.setImageResource(R.drawable.msg_reactions_expand);
                    ne9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = ne9Var.Q0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        ne9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        ane.s(ne9Var.z0, yle.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    g73 g73Var2 = ne9Var.z0;
                    int M = nm.M(28.0f);
                    int i9 = yle.c6;
                    ane.R(g73Var2, yle.g0(M, 0, so2.p(yle.v0(null, i9, false), 40)), null, ane.g(i9, 40), null);
                    ne9Var.z0.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
                    ne9Var.z0.setContentDescription(fj6.M0(2131754879, null));
                    ne9Var.W.addView(ne9Var.z0, euh.e(30, 30, 17));
                    ne9Var.z0.setOnClickListener(new View.OnClickListener(this) { // from class: de9
                        public final /* synthetic */ wa3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view9) {
                            byte b52 = b3;
                            wa3 wa3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view9.getLocationOnScreen(new int[2]);
                                    ne9 ne9Var2 = (ne9) wa3Var.e;
                                    view9.getMeasuredWidth();
                                    view9.getMeasuredHeight();
                                    new dv8(ne9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((ne9) wa3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view4 = ne9Var.W;
                }
                int topOffset = ((ne9Var.getLayoutParams().height - ((int) ne9Var.getTopOffset())) - ne9Var.getPaddingTop()) - ne9Var.getPaddingBottom();
                view4.setLayoutParams(new oh9(topOffset - nm.M(12.0f), topOffset));
                return new mg9(view4);
            default:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                switch (i) {
                    case 1:
                        pie pieVar4 = new pie(viewGroup.getContext());
                        pieVar4.o(R.drawable.msg_contact_add, fj6.M0(2131747455, null), true);
                        pieVar4.g(yle.p6, yle.o6);
                        ane.h(yle.X5, null, pieVar4);
                        view5 = pieVar4;
                        view7 = view5;
                        i3 = -2;
                        break;
                    case 2:
                        q9f q9fVar2 = new q9f(4, 0, null, viewGroup.getContext(), false, false);
                        ane.h(yle.X5, null, q9fVar2);
                        view7 = q9fVar2;
                        i3 = -2;
                        break;
                    case 3:
                        view5 = new tma(viewGroup.getContext(), (y69) null);
                        view7 = view5;
                        i3 = -2;
                        break;
                    case 4:
                        pie pieVar5 = new pie(viewGroup.getContext());
                        pieVar5.k(fj6.M0(2131747447, null), false);
                        pieVar5.g(-1, yle.j7);
                        ane.h(yle.X5, null, pieVar5);
                        view5 = pieVar5;
                        view7 = view5;
                        i3 = -2;
                        break;
                    case 5:
                        bm5 bm5Var2 = new bm5(viewGroup.getContext());
                        ane.h(yle.X5, null, bm5Var2);
                        view5 = bm5Var2;
                        view7 = view5;
                        i3 = -2;
                        break;
                    case 6:
                        tie tieVar = new tie(viewGroup.getContext());
                        ane.h(yle.X5, null, tieVar);
                        view5 = tieVar;
                        view7 = view5;
                        i3 = -2;
                        break;
                    case 7:
                        view7 = new fje(viewGroup.getContext());
                        i3 = -2;
                        break;
                    case 8:
                        LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                        linearLayout.setOrientation(1);
                        w8a w8aVar = new w8a(saveToGallerySettingsActivity.getParentActivity());
                        FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                        e3a e3aVar = new e3a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        e3aVar.setTextSize(nm.M(13.0f));
                        e3aVar.setText(nm.j0(524288L, true, false));
                        frameLayout.addView(e3aVar, euh.e(-2, -2, 83));
                        e3a e3aVar2 = new e3a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        e3aVar2.setTextSize(nm.M(13.0f));
                        frameLayout.addView(e3aVar2, euh.e(-2, -2, 81));
                        e3a e3aVar3 = new e3a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        e3aVar3.setTextSize(nm.M(13.0f));
                        e3aVar3.setText(nm.j0(4194304000L, true, false));
                        frameLayout.addView(e3aVar3, euh.e(-2, -2, 85));
                        long j = 4194304000L;
                        linearLayout.addView(frameLayout, euh.t(-1, 20, 0, 21, 10, 21, 0));
                        linearLayout.addView(w8aVar, euh.t(-1, 38, 0, 5, 0, 5, 4));
                        long j2 = saveToGallerySettingsActivity.k0().c;
                        if (j2 >= 0 && j2 <= 4194304000L) {
                            j = j2;
                        }
                        w8aVar.setReportChanges(true);
                        long j3 = j;
                        w8aVar.setDelegate(new vn2((byte) 16, this, w8aVar, e3aVar, e3aVar2, e3aVar3, false));
                        w8aVar.setProgress(((float) j3) > 7.340032E7f ? h50.B(j3 - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j3 - 524288) / 1.0433331E8f) * 0.7f);
                        w8aVar.y.o(false, w8aVar.getProgress());
                        ane.h(yle.X5, null, linearLayout);
                        view7 = linearLayout;
                        i3 = -2;
                        break;
                    case 9:
                        p9f p9fVar = new p9f(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                        if (gj3.D(saveToGallerySettingsActivity.b)) {
                            i5 = ((e) saveToGallerySettingsActivity).currentAccount;
                            O0 = mk7.w1(i5).b2(Long.valueOf(saveToGallerySettingsActivity.b));
                        } else {
                            i4 = ((e) saveToGallerySettingsActivity).currentAccount;
                            O0 = mk7.w1(i4).O0(Long.valueOf(-saveToGallerySettingsActivity.b));
                        }
                        p9fVar.a(null, O0);
                        ane.h(yle.X5, saveToGallerySettingsActivity.getResourceProvider(), p9fVar);
                        view6 = p9fVar;
                        view7 = view6;
                        i3 = -2;
                        break;
                    case 10:
                        view6 = new tma(viewGroup.getContext(), (y69) null);
                        view7 = view6;
                        i3 = -2;
                        break;
                    default:
                        i3 = -2;
                        break;
                }
                return zt6.i(view7, view7, -1, i3);
        }
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        int b;
        switch (this.d) {
            case 4:
                ArrayList arrayList = ((ne9) this.e).d;
                int i = ci9Var.f;
                if ((i == 0 || i == 3) && (b = ci9Var.b()) >= 0 && b < arrayList.size()) {
                    ((le9) ci9Var.a).f(((ee9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
